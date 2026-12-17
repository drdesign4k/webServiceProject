import 'package:flutter_test/flutter_test.dart';

import 'package:web_service_frontend/main.dart';

void main() {
  testWidgets('affiche l’écran initial', (WidgetTester tester) async {
    await tester.pumpWidget(const GestionEcoleApp());

    expect(find.text('Application de gestion scolaire'), findsOneWidget);
  });
}
