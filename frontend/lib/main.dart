import 'package:flutter/material.dart';

void main() {
  runApp(const GestionEcoleApp());
}

class GestionEcoleApp extends StatelessWidget {
  const GestionEcoleApp({super.key});

  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Gestion scolaire',
      theme: ThemeData(
        colorScheme: ColorScheme.fromSeed(seedColor: Colors.indigo),
        useMaterial3: true,
      ),
      home: const Scaffold(
        body: Center(child: Text('Application de gestion scolaire')),
      ),
    );
  }
}
