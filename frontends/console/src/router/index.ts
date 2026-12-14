import { createRouter, createWebHistory } from 'vue-router'
import { useUserStore } from '@/stores/user'

const routes = [
  { path: '/login', component: () => import('@/views/login.vue'), meta: { public: true } },
  {
    path: '/',
    component: () => import('@/layouts/AdminLayout.vue'),
    children: [
      { path: '', redirect: '/dashboard' },
      { path: 'dashboard', component: () => import('@/views/dashboard.vue'), meta: { title: '工作台' } },
      { path: 'users', component: () => import('@/views/users.vue'), meta: { title: '用户管理' } },
      { path: 'orders', component: () => import('@/views/orders.vue'), meta: { title: '订单管理' } },
      { path: 'hr', component: () => import('@/views/hr.vue'), meta: { title: '人事排班' } },
      { path: 'attendance', component: () => import('@/views/attendance.vue'), meta: { title: '考勤管理' } },
      { path: 'payroll', component: () => import('@/views/payroll.vue'), meta: { title: '工资管理' } },
      { path: 'warehouse', component: () => import('@/views/warehouse.vue'), meta: { title: '仓库管理' } },
      { path: 'inspection', component: () => import('@/views/inspection.vue'), meta: { title: '成品检验' } },
      { path: 'news', component: () => import('@/views/news.vue'), meta: { title: '新闻公告' } },
    ],
  },
]

const router = createRouter({ history: createWebHistory(), routes })

router.beforeEach((to, _from, next) => {
  const user = useUserStore()
  if (!to.meta.public && !user.token) next('/login')
  else next()
})

export default router
