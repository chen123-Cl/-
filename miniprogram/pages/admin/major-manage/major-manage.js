const { get, post, del } = require('../../../utils/request');

Page({
  data: {
    list: [],
    showForm: false,
    form: { name: '', code: '' },
    loading: false
  },

  onLoad() {
    this.loadList();
  },

  loadList() {
    this.setData({ loading: true });
    get('/api/admin/major/list').then(data => {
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

  submit() {
    post('/api/admin/major/add', this.data.form).then(() => {
      wx.showToast({ title: '添加成功', icon: 'success' });
      this.setData({ showForm: false, form: { name: '', code: '' } });
      this.loadList();
    });
  },

  deleteItem(e) {
    const id = e.currentTarget.dataset.id;
    del(`/api/admin/major/delete/${id}`).then(() => {
      wx.showToast({ title: '删除成功', icon: 'success' });
      this.loadList();
    });
  }
});
