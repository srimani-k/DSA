import java.util.*;

public class FindAllPossibleRecipesFromGivenSupplies_2115 {


    //bfs - topo - kahn's algo
    public static List<String> findAllRecipes(String[] recipes, List<List<String>> ingredients, String[] supplies) {

        List<String> result = new ArrayList<>();
        Map<String, Integer> indegree = new HashMap<>();
        //  recipe   indegree

        Map<String,List<String>> ingredientsToRecipes = new HashMap<>();
        //  ingr    recipes that needs the ingr

        for(int i=0;i<recipes.length;i++){
            indegree.put(recipes[i],ingredients.get(i).size());
        }

        for(int i=0;i<recipes.length;i++){

                for (String ing : ingredients.get(i)) {
                    ingredientsToRecipes
                            .computeIfAbsent(ing, k -> new ArrayList<>())
                            .add(recipes[i]);

//                    if (!ingredientsToRecipes.containsKey(ing)) {
//                        ingredientsToRecipes.put(ing, new ArrayList<>());
//                    }
//
//                    ingredientsToRecipes.get(ing).add(recipes[i]);
                }
        }
        //

        Queue<String> q = new LinkedList<>();
        for(String supply : supplies){
            q.offer(supply);
        }

        while(!q.isEmpty()){

            String ingredient = q.poll();

            //check in ingreiendstoRecipes map for flour's recipes and decrement indegree of that recipe.
            List<String> dependentRecipes =
                    ingredientsToRecipes.getOrDefault(ingredient, new ArrayList<>());

            for(String recipe : dependentRecipes){
                indegree.put(recipe, indegree.get(recipe)-1);

                if(indegree.get(recipe)==0){
                    q.offer(recipe);
                    result.add(recipe);
                }
            }

        }


    return result;
    }

    public static void main(String[] args) {

        String[] recipes = {"bread", "sandwich"};

        List<List<String>> ingredients = Arrays.asList(
                Arrays.asList("flour", "yeast"),
                Arrays.asList("bread", "cheese")
        );

        String[] supplies = {"flour", "yeast", "cheese"};

        System.out.println(findAllRecipes(recipes, ingredients, supplies));
    }
}
