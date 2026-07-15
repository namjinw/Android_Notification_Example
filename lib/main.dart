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
      routes: {'/': (context) => MainPage(), '/sub': (context) => SubPage()},
      title: 'Flutter Demo',
      debugShowCheckedModeBanner: false,
      theme: ThemeData(colorScheme: .fromSeed(seedColor: Colors.deepPurple)),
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
    child: Column(
      mainAxisAlignment: .center,
      spacing: 35,
      children: [
        button('Simple', () => _onCall('simple')),
        button('Update', () => _onCall('update')),
        button('Cancel', () => _onCall('cancel')),
        button('Progress', () => _onCall('progress')),
        button(
          'DEFAULT SCREEN',
          () => Navigator.pushNamedAndRemoveUntil(
            context,
            '/sub',
            (route) => true,
          ),
        ),
      ],
    ),
  );

  Widget button(text, click) => ElevatedButton(
    style: ElevatedButton.styleFrom(backgroundColor: Colors.deepPurpleAccent),
    onPressed: click,
    child: Text(
      text == 'DEFAULT SCREEN' ? text : '$text Notification',
      style: TextStyle(fontWeight: .bold, fontSize: 18, color: Colors.white),
    ),
  );
}

class SubPage extends StatefulWidget {
  const SubPage({super.key});

  @override
  State<SubPage> createState() => _SubPageState();
}

class _SubPageState extends State<SubPage> {
  @override
  Widget build(BuildContext context) {
    return Scaffold(backgroundColor: Colors.white, body: content());
  }

  Widget content() => SizedBox.expand(
    child: Column(
      mainAxisAlignment: .center,
      children: [
        Text(
          'Coming from Main Screen.',
          style: TextStyle(
            fontWeight: .bold,
            fontSize: 24,
            color: Colors.black,
          ),
        ),
      ],
    ),
  );
}
