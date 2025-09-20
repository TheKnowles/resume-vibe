import { createRouter, createWebHistory } from 'vue-router'
import Home from '../views/Home.vue'
import CreateResume from '../views/CreateResume.vue'
import EditResume from '../views/EditResume.vue'

const routes = [
  {
    path: '/',
    name: 'Home',
    component: Home
  },
  {
    path: '/create',
    name: 'CreateResume',
    component: CreateResume
  },
  {
    path: '/edit/:id',
    name: 'EditResume',
    component: EditResume,
    props: true
  }
]

const router = createRouter({
  history: createWebHistory(),
  routes
})

export default router