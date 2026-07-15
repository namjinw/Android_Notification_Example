import 'package:flutter/material.dart';
import 'package:flutter/services.dart';

void main() {
  runApp(const MyApp());
}

class MyApp extends StatelessWidget {
  const MyApp({super.key});

  // This widget is the root of your application.
  @override
  Widget build(BuildContext context) {
    return MaterialApp(
      title: 'Flutter Demo',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(
        colorScheme: .fromSeed(seedColor: Colors.deepPurple),
      ),
      home: const MainPage(),
    );
  }
}

class MainPage extends StatefulWidget {
  const MainPage({super.key});

  @override
  State<MainPage> createState() => _MainPageState();
}

class _MainPageState extends State<MainPage> {
  final channel = MethodChannel('kotlin');
  void _onCall(text) => channel.invokeMethod(text);
  
  @override
  Widget build(BuildContext context) {
    return Scaffold(backgroundColor: Colors.white, body: content());
  }
  


  Widget content() => SizedBox.expand(
    child: Column(mainAxisAlignment: .center, spacing: 35, children: [
      button('Simple', () => _onCall('simple')),
      button('Update', () => _onCall('update')),
      button('Cancel', () => _onCall('cancel')),
    ]),
  );

  Widget button(text, click) => ElevatedButton(
    style: ElevatedButton.styleFrom(
      backgroundColor: Colors.deepPurpleAccent
    ),
    onPressed: click,
    child: Text('$text Notification', style: TextStyle(fontWeight: .bold, fontSize: 18, color: Colors.white)),
  );
}
