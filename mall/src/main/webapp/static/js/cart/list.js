new Vue({
    el: '#app',
    data() {
        return {
            cartItems: [],
            loading: true
        }
    },
    computed: {
        // 总数量
        totalAmount() {
            return this.cartItems.reduce((sum, item) => sum + item.amount, 0);
        },
        // 总价格
        totalPrice() {
            return this.cartItems.reduce((sum, item) => sum + item.subtotal, 0);
        }
    },
    created() {
        this.loadCartItems();
    },
    methods: {
        // 动态获取上下文路径
        getContextPath() {
            const path = window.location.pathname;
            const idx = path.indexOf('/cart/');
            if (idx > 0) {
                return path.substring(0, idx);
            }
            return '';
        },

        // 加载购物车列表
        async loadCartItems() {
            this.loading = true;
            try {
                const response = await fetch(this.getContextPath() + '/api/cart/list');
                const data = await response.json();
                if (data.code === 200) {
                    this.cartItems = data.data;
                } else {
                    this.$message.error(data.message || '加载失败');
                }
            } catch (error) {
                this.$message.error('加载失败: ' + error.message);
            } finally {
                this.loading = false;
            }
        },

        // 结算
        checkout() {
            this.$alert('结算功能暂未实现，这是一个演示项目！', '提示', {
                confirmButtonText: '确定',
                type: 'info'
            });
        },

        // 页面跳转
        goTo(url) {
            window.location.href = this.getContextPath() + '/' + url;
        }
    }
});