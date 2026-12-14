import { createRouter, createWebHistory } from 'vue-router'

const routes = [
  { path: '/', component: () => import('@/views/home.vue'), meta: { title: '首页' } },
  { path: '/login', component: () => import('@/views/login.vue') },
  { path: '/orders', component: () => import('@/views/orders.vue'), meta: { title: '我的订单' } },
  { path: '/news', component: () => import('@/views/news.vue'), meta: { title: '新闻公告' } },
  { path: '/user', component: () => import('@/views/user.vue'), meta: { title: '个人中心' } },
]

export default createRouter({ history: createWebHistory(), routes })
