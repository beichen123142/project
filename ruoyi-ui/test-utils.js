// 测试优化后的工具函数

// 导入工具函数
const ruoyi = require('./src/utils/ruoyi');
const { parseTime, selectDictLabel, selectDictLabels, sprintf, mergeRecursive, parseStrEmpty, handleTree, tansParams, blobValidate } = ruoyi;

// 测试用例
console.log('=== 测试工具函数 ===');

// 测试 parseTime 函数
console.log('\n1. 测试 parseTime 函数:');
console.log('当前时间:', parseTime(new Date()));
console.log('时间戳:', parseTime(1620000000000));
console.log('时间字符串:', parseTime('2021-05-03 12:00:00'));

// 测试 selectDictLabel 函数
console.log('\n2. 测试 selectDictLabel 函数:');
const dictData = {
  0: { value: '0', label: '男' },
  1: { value: '1', label: '女' }
};
console.log('性别为0:', selectDictLabel(dictData, '0'));
console.log('性别为1:', selectDictLabel(dictData, '1'));
console.log('性别为2:', selectDictLabel(dictData, '2'));

// 测试 selectDictLabels 函数
console.log('\n3. 测试 selectDictLabels 函数:');
console.log('性别为0,1:', selectDictLabels(dictData, '0,1'));
console.log('性别为0,1 (数组):', selectDictLabels(dictData, ['0', '1']));
console.log('性别为0,2:', selectDictLabels(dictData, '0,2'));

// 测试 sprintf 函数
console.log('\n4. 测试 sprintf 函数:');
console.log('Hello %s:', sprintf('Hello %s', 'World'));
console.log('Hello %s, I am %s:', sprintf('Hello %s, I am %s', 'World', 'AI'));

// 测试 parseStrEmpty 函数
console.log('\n5. 测试 parseStrEmpty 函数:');
console.log('空字符串:', parseStrEmpty(''));
console.log('undefined:', parseStrEmpty('undefined'));
console.log('null:', parseStrEmpty('null'));
console.log('正常字符串:', parseStrEmpty('test'));

// 测试 mergeRecursive 函数
console.log('\n6. 测试 mergeRecursive 函数:');
const source = { a: 1, b: { c: 2 } };
const target = { b: { d: 3 }, e: 4 };
console.log('合并结果:', mergeRecursive(source, target));

// 测试 handleTree 函数
console.log('\n7. 测试 handleTree 函数:');
const treeData = [
  { id: 1, parentId: 0, name: '节点1' },
  { id: 2, parentId: 1, name: '节点1-1' },
  { id: 3, parentId: 1, name: '节点1-2' },
  { id: 4, parentId: 0, name: '节点2' }
];
console.log('树形结构:', handleTree(treeData));

// 测试 tansParams 函数
console.log('\n8. 测试 tansParams 函数:');
const params = { a: 1, b: 'test', c: { d: 2, e: 3 } };
console.log('参数转换:', tansParams(params));

// 测试 blobValidate 函数
console.log('\n9. 测试 blobValidate 函数:');
const blob = new Blob(['test'], { type: 'text/plain' });
const jsonBlob = new Blob(['{"test": 1}'], { type: 'application/json' });
console.log('文本blob:', blobValidate(blob));
console.log('json blob:', blobValidate(jsonBlob));

console.log('\n=== 测试完成 ===');