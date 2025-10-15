(ns sistema-notas.core
  (:gen-class))

(def limite-aprovacao 60)

(defn classificar-nota [nota]
  (cond
    (>= nota 90) "A"
    (>= nota 80) "B"
    (>= nota 70) "C"
    (>= nota 60) "D"
    :else "F"))

(defn -main []
  (println "Quantos alunos na turma?")
  (let [qtd (Integer/parseInt (read-line))]
    (loop [i 1
           soma 0
           aprovados 0]
      (if (<= i qtd)
        (do
          (println (str "\nNome do aluno " i ":"))
          (let [nome (read-line)]
            (println "Nota:")
            (let [nota (Double/parseDouble (read-line))
                  conceito (classificar-nota nota)
                  novo-soma (+ soma nota)
                  novo-aprovados (if (>= nota limite-aprovacao)
                                   (inc aprovados)
                                   aprovados)]
              (println (str nome " - Conceito: " conceito))
              (recur (inc i) novo-soma novo-aprovados))))
        (let [media (/ soma qtd)]
          (println "\nMédia da turma:" media)
          (println "Aprovados:" aprovados)
          (if (>= media 80)
            (println "Desempenho geral: Turma excelente!")
            (if (>= media 60)
              (println "Desempenho geral: Bom desempenho!")
              (println "Desempenho geral: É necessário melhorar!"))))))))
