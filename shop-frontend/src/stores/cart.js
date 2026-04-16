import { defineStore } from 'pinia'
import { ref, computed } from 'vue'

export const useCartStore = defineStore('cart', () => {
  const items = ref(JSON.parse(localStorage.getItem('cart') || '[]'))

  const total = computed(() => {
    return items.value.reduce((sum, item) => sum + item.price * item.number, 0)
  })

  const count = computed(() => {
    return items.value.reduce((sum, item) => sum + item.number, 0)
  })

  function addItem(product, number) {
    const existItem = items.value.find(item => item.productId === product.id)
    if (existItem) {
      existItem.number += number
    } else {
      items.value.push({
        productId: product.id,
        name: product.pname,
        price: product.sprice,
        pic: product.pic,
        number: number
      })
    }
    saveCart()
  }

  function removeItem(productId) {
    const index = items.value.findIndex(item => item.productId === productId)
    if (index > -1) {
      items.value.splice(index, 1)
      saveCart()
    }
  }

  function updateNumber(productId, number) {
    const item = items.value.find(item => item.productId === productId)
    if (item) {
      item.number = number
      saveCart()
    }
  }

  function clearCart() {
    items.value = []
    saveCart()
  }

  function saveCart() {
    localStorage.setItem('cart', JSON.stringify(items.value))
  }

  return {
    items,
    total,
    count,
    addItem,
    removeItem,
    updateNumber,
    clearCart
  }
})
