new Vue({
    el: '#app',
    data() {
        return {
            form: {
                name: '',
                price: 0,
                color: '',
                size: '',
                stock: 0
            },
            rules: {
                name: [
                    {required: true, message: '请输入商品名称', trigger: 'blur'}
                ],
                price: [
                    {required: true, message: '请输入商品价格', trigger: 'blur'}
                ],
                color: [
                    {required: true, message: '请输入颜色', trigger: 'blur'}
                ],
                size: [
                    {required: true, message: '请输入尺码', trigger: 'blur'}
                ],
                stock: [
                    {required: true, message: '请输入库存', trigger: 'blur'}
                ]
            },
            submitting: false
        }
    },
    methods: {
        // 动态获取上下文路径
        getContextPath() {
            const path = window.location.pathname;
            const idx = path.indexOf('/product/');
            if (idx > 0) {
                return path.substring(0, idx);
            }
            return '';
        },

        // 提交表单
        submitForm() {
            this.$refs.productForm.validate(async (valid) => {
                if (valid) {
                    this.submitting = true;
                    try {
                        const response = await fetch(this.getContextPath() + '/api/product/add', {
                            method: 'POST',
                            headers: {
                                'Content-Type': 'application/x-www-form-urlencoded',
                            },
                            body: new URLSearchParams(this.form)
                        });
                        const data = await response.json();
                        if (data.code === 200) {
                            this.$message.success('添加成功！');
                            setTimeout(() => {
                                window.location.href = this.getContextPath() + '/product/list.html';
                            }, 1500);
                        } else {
                            this.$message.error(data.message || '添加失败');
                        }
                    } catch (error) {
                        this.$message.error('添加失败: ' + error.message);
                    } finally {
                        this.submitting = false;
                    }
                }
            });
        },

        // 重置表单
        resetForm() {
            this.$refs.productForm.resetFields();
        },

        // 页面跳转
        goTo(url) {
            window.location.href = this.getContextPath() + '/' + url;
        }
    }
});