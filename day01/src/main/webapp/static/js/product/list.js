new Vue({
    el: '#app',
    data() {
        return {
            products: [],
            loading: true
        }
    },
    created() {
        this.loadProducts();
    },
    methods: {
        // 动态获取上下文路径
        getContextPath() {
            const path = window.location.pathname;
            // 查找 /product/ 的位置
            const idx = path.indexOf('/product/');
            if (idx > 0) {
                return path.substring(0, idx);
            }
            return '';
        },

        // 加载商品列表
        async loadProducts() {
            this.loading = true;
            try {
                const response = await fetch(this.getContextPath() + '/api/product/list');
                const data = await response.json();
                if (data.code === 200) {
                    this.products = data.data.map(item => ({
                        ...item,
                        quantity: 1
                    }));
                } else {
                    this.$message.error(data.message || '加载失败');
                }
            } catch (error) {
                this.$message.error('加载失败: ' + error.message);
            } finally {
                this.loading = false;
            }
        },

        // 查看详情
        viewDetail(id) {
            window.location.href = this.getContextPath() + '/product/detail.html?id=' + id;
        },

        // 添加到购物车
        async addToCart(product) {
            try {
                const response = await fetch(this.getContextPath() + '/api/cart/add', {
                    method: 'POST',
                    headers: {
                        'Content-Type': 'application/x-www-form-urlencoded',
                    },
                    body: `productId=${product.id}&quantity=${product.quantity}`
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