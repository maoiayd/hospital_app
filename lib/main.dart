import 'package:flutter/material.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  @override
  Widget build(BuildContext context) {
    return const MaterialApp(
      debugShowCheckedModeBanner: false,
      home: TestPage(),
    );
  }
}

class TestPage extends StatelessWidget {
  const TestPage({super.key});

  @override
  Widget build(BuildContext context) {
    return Scaffold(
      appBar: AppBar(
        title: const Text('التطبيق شغال'),
        backgroundColor: Colors.blue,
      ),
      body: const Center(
        child: Text(
          'لو شفت الكلام دا معناها كل شي تمام ✅',
          style: TextStyle(fontSize: 20),
        ),
      ),
    );
  }
}