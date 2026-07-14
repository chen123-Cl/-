const { get, post, del } = require('../../../utils/request');

Page({
  data: {
    list: [],
    showForm: false,
    form: { name: '', majorId: '', grade: '' },
    majors: [],
    loading: false
  },

  onLoad() {
    this.loadMajors();
    this.loadList();
  },

  loadMajors() {
    get('/api/admin/major/list').then(data => {
      this.setData({ majors: data || [] });
    });
  },

  loadList() {
    this.setData({ loading: true });
    get('/api/admin/class/list').then(data => {
      this.setData({ list: data || [], loading: false });
    });
  },

  toggleForm() {
    this.setData({ showForm: !this.data.showForm });
  },

  onInput(e) {
    const field = e.currentTarget.dataset.field;
    this.setData({ [`form.${field}`]: e.detail.value });
  },

  onMajorChange(e) {
    this.setData({ 'form.majorId': this.data.majors[e.detail.value].id });
  },

  submit() {
    post('/api/admin/class/add', this.data.form).then(() => {
      wx.showToast({ title: '添加成功', icon: 'success' });
      this.setData({ showForm: false, form: { name: '', majorId: '', grade: '' } });
      this.loadList();
    });
  },

  deleteItem(e) {
    const id = e.currentTarget.dataset.id;
    del(`/api/admin/class/delete/${id}`).then(() => {
      wx.showToast({ title: '删除成功', icon: 'success' });
      this.loadList();
    });
  }
});
