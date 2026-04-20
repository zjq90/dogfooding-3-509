import { defineStore } from 'pinia'

export const useCartStore = defineStore('cart', {
  state: () => ({
    items: JSON.parse(localStorage.getItem('cart') || '[]')
  }),
  
  actions: {
    addToCart(product, quantity = 1) {
      const existItem = this.items.find(item => item.pid === product.pid)
      if (existItem) {
        existItem.number += quantity
      } else {
        this.items.push({
          pid: product.pid,
          pname: product.pname,
          pic: product.pic,
          sprice: product.sprice,
          number: quantity
        })
      }
      this.saveToLocal()
    },
    
    updateQuantity(pid, quantity) {
      const item = this.items.find(item => item.pid === pid)
      if (item) {
        item.number = quantity
        this.saveToLocal()
      }
    },
    
    removeFromCart(pid) {
      this.items = this.items.filter(item => item.pid !== pid)
      this.saveToLocal()
    },
    
    clearCart() {
      this.items = []
      this.saveToLocal()
    },
    
    saveToLocal() {
      localStorage.setItem('cart', JSON.stringify(this.items))
    }
  },
  
  getters: {
    totalPrice: (state) => {
      return state.items.reduce((sum, item) => sum + item.sprice * item.number, 0)
    },
    totalCount: (state) => {
      return state.items.reduce((sum, item) => sum + item.number, 0)
    }
  }
})
