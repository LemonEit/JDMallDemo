new Vue({
    el: '#app',
    data() {
        return {
            product: {},
            quantity: 1,
            loading: true
        }
    },
    created() {
        this.loadProductDetail();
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

        // 获取URL参数
        getUrlParam(name) {
            const urlParams = new URLSearchParams(window.location.search);
            return urlParams.get(name);
        },

        // 加载商品详情
        async loadProductDetail() {
            const id = this.getUrlParam('id');
            if (!id) {
                this.$message.error('缺少商品ID参数');
                return;
            }

            this.loading = true;
            try {
                const response = await fetch(this.getContextPath() + '/api/product/detail?id=' + id);
                const data = await response.json();
                if (data.code === 200) {
                    this.product = data.data;
                } else {
                    this.$message.error(data.message || '加载失败');
                }
            } catch (error) {
                this.$message.error('加载失败: ' + error.message);
            } finally {
                this.loading = false;
            }
        },

        // 添加到购物车
        async addToCart() {
            try {
                const response = await fetch(this.getContextPath() + '/api/cart/add', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/x-www-form-urlencoded',
                    },
                    body: `productId=${this.product.id}&quantity=${this.quantity}`
                });
                const data = await response.json();
                if (data.code === 200) {
                    this.$message.success('添加成功！');
                } else {
                    this.$message.error(data.message || '添加失败');
                }
            } catch (error) {
                this.$message.error('添加失败: ' + error.message);
            }
        },

        // 页面跳转
        goTo(url) {
            window.location.href = this.getContextPath() + '/' + url;
        }
    }
});