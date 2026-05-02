# Assignment - MyHashTable and BST

This project contains custom implementations of:

- MyHashTable<K, V> using separate chaining
- Binary Search Tree BST<K, V>
- Custom hashCode() testing class
- Student class for values
- Main class for testing

## MyHashTable
The hash table uses an array of chains. Each chain is a linked list of HashNode objects.

## BST
The BST stores key-value pairs. Keys are ordered using Comparable. The iterator uses in-order traversal.

## Testing
Main.java tests:
- put
- get
- remove
- contains
- getKey
- bucket distribution with 10000 elements
- BST put/get/delete/size
- BST in-order iteration with both key and value