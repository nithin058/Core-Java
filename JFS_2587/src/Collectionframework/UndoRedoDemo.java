package Collectionframework;
import java.util.Deque;
import java.util.ArrayDeque;
public class UndoRedoDemo {
		public static void main(String[] args) {
			Deque<Integer> UndoStack=new ArrayDeque<Integer>();
			Deque<Integer> RedoStack=new ArrayDeque<Integer>();
			
			UndoStack.push(56);
			UndoStack.push(60);
			UndoStack.push(78);
			
			System.out.println(UndoStack);
			
			Integer poppedelement=UndoStack.pop();
			System.out.println(poppedelement);
			
			RedoStack.push(poppedelement);
}
}
