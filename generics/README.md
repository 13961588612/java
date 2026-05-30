# Java 1.8 泛型知识体系

专业级泛型学习项目，每个知识点对应一个可运行的 Demo 类。

## 环境要求

- JDK 1.8+
- Maven 3.6+

## 编译与测试

```bash
cd generics
mvn compile
mvn test
```

## 运行示例

每个 Demo 类均包含 `main` 方法，可直接运行：

```bash
mvn exec:java -Dexec.mainClass="com.study.generics.wildcards.PecsPrincipleDemo"
```

或在 IDE 中打开对应类运行 `main`。

## 章节索引

| 章节 | 包路径 | 知识点数 |
|------|--------|----------|
| 01 基础概念 | `com.study.generics.basics` | 5 |
| 02 声明语法 | `com.study.generics.declaration` | 6 |
| 03 有界类型 | `com.study.generics.bounded` | 5 |
| 04 通配符 PECS | `com.study.generics.wildcards` | 6 |
| 05 继承规则 | `com.study.generics.inheritance` | 5 |
| 06 类型擦除 | `com.study.generics.erasure` | 5 |
| 07 原始类型 | `com.study.generics.rawtypes` | 3 |
| 08 数组与集合 | `com.study.generics.arrays` | 5 |
| 09 反射 | `com.study.generics.reflection` | 6 |
| 10 设计模式 | `com.study.generics.patterns` | 8 |
| 11 陷阱实践 | `com.study.generics.pitfalls` | 7 |
| 12 Java 8 结合 | `com.study.generics.java8` | 5 |

## 推荐学习顺序

1. 01 → 02 → 03（语法基础）
2. 04 PECS（分水岭，务必掌握）
3. 05 → 06 → 07 → 08（规则与限制）
4. 09 Type Token（框架级思维）
5. 10 → 12（实战模式）
6. 11 踩坑总结

## 编译警告

项目启用 `-Xlint:unchecked`，故意保留部分 unchecked 示例供观察。生产代码应消除所有警告。

---

## 文件清单说明

### 项目结构总览

```
generics/
├── pom.xml                                          # Maven 配置（Java 1.8、JUnit 4、-Xlint:unchecked）
├── README.md                                        # 项目说明与文件索引
└── src/
    ├── main/java/com/study/generics/
    │   ├── common/                                  # 公共支撑类（8 个）
    │   ├── basics/                                  # 01 基础概念（5 个 Demo）
    │   ├── declaration/                             # 02 声明语法（6 个 Demo）
    │   ├── bounded/                                 # 03 有界类型（5 个 Demo）
    │   ├── wildcards/                               # 04 通配符 PECS（6 个 Demo）
    │   ├── inheritance/                             # 05 继承规则（5 个 Demo）
    │   ├── erasure/                                 # 06 类型擦除（5 个 Demo）
    │   ├── rawtypes/                                # 07 原始类型（3 个 Demo）
    │   ├── arrays/                                  # 08 数组与集合（5 个 Demo）
    │   ├── reflection/                              # 09 反射（5 Demo + 2 支撑类）
    │   ├── patterns/                                # 10 设计模式（8 个 Demo）
    │   ├── pitfalls/                                # 11 陷阱实践（7 个 Demo）
    │   └── java8/                                   # 12 Java 8 结合（5 个 Demo）
    └── test/java/com/study/generics/                # 单元测试（5 个）
```

**统计：** 配置文件 2 个 · 公共类 8 个 · Demo 66 个 · 测试 5 个 · **合计 81 个文件**

---

### 配置文件

| 文件 | 说明 |
|------|------|
| `pom.xml` | Maven 项目配置：`source/target=1.8`，依赖 JUnit 4.13.2，编译启用 `-Xlint:unchecked` |
| `README.md` | 学习路线、章节索引、文件清单（本文件） |

---

### 公共支撑类 `common/`

| 文件 | 类型 | 说明 |
|------|------|------|
| `Box.java` | 支撑类 | 基础泛型容器，供多章节复用 |
| `Pair.java` | 支撑类 | 双类型参数 `Pair<L,R>` 示例 |
| `Parent.java` | 支撑类 | 泛型父类，供继承章节使用 |
| `Child.java` | 支撑类 | `Child<T> extends Parent<T>` |
| `NumberBox.java` | 支撑类 | 固定类型 `Box<Number>` 子类 |
| `Entity.java` | 支撑类 | 带 ID 的抽象实体基类 |
| `User.java` | 支撑类 | `Entity<Long>` 示例实体 |
| `DemoRunner.java` | 入口 | 可选统一入口，打印推荐学习路径 |

---

### 01 基础概念 `basics/`

| 文件 | 知识点 | 核心内容 |
|------|--------|----------|
| `TypeSafetyDemo.java` | 1.1 | 类型安全 vs `Object` + 强转，对比 good/bad |
| `ParameterizedTypeDemo.java` | 1.2 | 参数化类型，`Box<T>` / `Pair<K,V>` |
| `TypeErasureOverviewDemo.java` | 1.3 | 类型擦除概览，运行时 `List` 类型相同 |
| `PrimitiveVsWrapperDemo.java` | 1.4 | 不能用 `List<int>`，自动装箱/拆箱 |
| `NamingConventionDemo.java` | 1.5 | `T/E/K/V/N/R` 命名约定与 Repository 示例 |

---

### 02 声明语法 `declaration/`

| 文件 | 知识点 | 核心内容 |
|------|--------|----------|
| `GenericClassDemo.java` | 2.1 | 泛型类 `Box<T>` |
| `GenericInterfaceDemo.java` | 2.2 | 泛型接口，保留/固定类型参数 |
| `GenericMethodDemo.java` | 2.3 | 泛型方法 `<T> asList` / `swap` |
| `DiamondOperatorDemo.java` | 2.4 | 钻石操作符 `<>` |
| `StaticMemberLimitDemo.java` | 2.5 | 静态成员不能使用类类型参数 |
| `MultipleTypeParamsDemo.java` | 2.6 | 多类型参数 `Map<K,V>` / `Triple<A,B,C>` |

---

### 03 有界类型 `bounded/`

| 文件 | 知识点 | 核心内容 |
|------|--------|----------|
| `UpperBoundDemo.java` | 3.1 | `T extends Number` 上界 |
| `MultipleBoundsDemo.java` | 3.2 | 多重上界 `T extends A & B` |
| `LowerBoundLimitDemo.java` | 3.3 | 声明中不能用 `super`，仅通配符 |
| `FBoundedDemo.java` | 3.4 | F-Bounded：`Enum` / Builder 自类型返回 |
| `ComparableBoundDemo.java` | 3.5 | `T extends Comparable<T>` 排序 |

---

### 04 通配符 PECS `wildcards/` ⭐ 核心

| 文件 | 知识点 | 核心内容 |
|------|--------|----------|
| `UnboundedWildcardDemo.java` | 4.1 | 无界通配符 `?` |
| `ExtendsWildcardDemo.java` | 4.2 | `? extends T` 生产者，只读 |
| `SuperWildcardDemo.java` | 4.3 | `? super T` 消费者，只写 |
| `PecsPrincipleDemo.java` | 4.4 | **PECS 原则**，`copy` / `sum` |
| `TypeParamVsWildcardDemo.java` | 4.5 | `<T>` vs `<?>` 选型 |
| `WildcardCaptureDemo.java` | 4.6 | 通配符捕获辅助方法 |

---

### 05 继承规则 `inheritance/`

| 文件 | 知识点 | 核心内容 |
|------|--------|----------|
| `GenericInheritanceDemo.java` | 5.1 | `Child<T> extends Parent<T>` |
| `FixedTypeParamDemo.java` | 5.2 | 固定类型 `StringBox extends Box<String>` |
| `MultipleInterfaceDemo.java` | 5.3 | 泛型接口多实现 |
| `CovarianceDemo.java` | 5.4 | 协变/逆变：`extends` / `super` |
| `BridgeMethodDemo.java` | 5.5 | 桥接方法（可用 `javap -c` 观察） |

---

### 06 类型擦除 `erasure/`

| 文件 | 知识点 | 核心内容 |
|------|--------|----------|
| `ErasureRulesDemo.java` | 6.1 | 擦除规则：无界→Object，有界→上界 |
| `ErasureLimitationsDemo.java` | 6.2 | 不能 `new T()` / `instanceof T` |
| `OverloadErasureConflictDemo.java` | 6.3 | 擦除导致重载冲突 |
| `RuntimeTypeLossDemo.java` | 6.4 | 运行时类型信息丢失 |
| `SuppressWarningsDemo.java` | 6.5 | `@SuppressWarnings("unchecked")` 规范 |

---

### 07 原始类型 `rawtypes/`

| 文件 | 知识点 | 核心内容 |
|------|--------|----------|
| `RawTypeDemo.java` | 7.1 | Raw Type vs Parameterized |
| `RawMixedDangerDemo.java` | 7.2 | Raw 与 Parameterized 混用隐患 |
| `MigrationStrategyDemo.java` | 7.3 | 遗留代码迁移：TypedCache 包装层 |

---

### 08 数组与集合 `arrays/`

| 文件 | 知识点 | 核心内容 |
|------|--------|----------|
| `GenericArrayForbiddenDemo.java` | 8.1 | 禁止 `new T[n]` |
| `GenericArrayPatternDemo.java` | 8.2 | `(T[]) new Object[n]` 安全模式 |
| `ListArrayHeapPollutionDemo.java` | 8.3 | 堆污染 Heap Pollution |
| `CollectionFrameworkDemo.java` | 8.4 | List/Set/Map/Iterator 泛型 API |
| `UnmodifiableGenericDemo.java` | 8.5 | 不可变泛型集合 |

---

### 09 反射与 Type Token `reflection/` ⭐ 核心

| 文件 | 类型 | 知识点 | 核心内容 |
|------|------|--------|----------|
| `TypeHierarchyDemo.java` | Demo | 9.1 | `Type` 体系：ParameterizedType / GenericArrayType |
| `GenericSignatureDemo.java` | Demo | 9.2 | `getGenericSuperclass()` 获取泛型签名 |
| `TypeTokenDemo.java` | Demo | 9.3 | 类型令牌使用示例 |
| `SuperTypeToken.java` | 支撑类 | 9.4 | Super Type Token 基类 |
| `SuperTypeTokenDemo.java` | Demo | 9.4 | 匿名子类保留 ParameterizedType |
| `TypeReference.java` | 支撑类 | 9.3/9.4 | Gson 同款命名，继承 SuperTypeToken |
| `RuntimeGenericRebuildDemo.java` | Demo | 9.5 | 运行时泛型重建，ORM/JSON 框架思维 |

---

### 10 设计模式 `patterns/`

| 文件 | 知识点 | 核心内容 |
|------|--------|----------|
| `GenericFactoryDemo.java` | 10.1 | `Class<T>` 泛型工厂 |
| `GenericSingletonDemo.java` | 10.2 | 泛型单例 Comparator |
| `SelfTypeBuilderDemo.java` | 10.3 | 自类型 Builder |
| `HeterogeneousContainerDemo.java` | 10.4 | 类型安全异构容器（Effective Java） |
| `FunctionalInterfaceDemo.java` | 10.5 | Function / Predicate / Supplier |
| `StreamGenericDemo.java` | 10.6 | Stream 泛型：`map` / `collect` |
| `OptionalGenericDemo.java` | 10.7 | `Optional<T>` 避免 null |
| `GenericRepositoryDemo.java` | 10.8 | `Repository<T, ID>` 分层 |

---

### 11 陷阱与最佳实践 `pitfalls/`

| 文件 | 知识点 | 核心内容 |
|------|--------|----------|
| `SuppressWarningsBestPracticeDemo.java` | 11.1 | 最小范围抑制 + 注释原因 |
| `ApiWildcardBestPracticeDemo.java` | 11.2 | 对外 API 用通配符 |
| `AvoidCastChainDemo.java` | 11.3 | 避免 Object 强转链 |
| `EqualsHashCodeDemo.java` | 11.4 | equals/hashCode 与泛型 |
| `SerializableGenericDemo.java` | 11.5 | 序列化时类型信息丢失 |
| `GenericCopyDemo.java` | 11.6 | 类型安全 copy API |
| `GenericTestDemo.java` | 11.7 | 测试思路（配合 test 目录） |

---

### 12 Java 8 结合 `java8/`

| 文件 | 知识点 | 核心内容 |
|------|--------|----------|
| `MethodReferenceDemo.java` | 12.1 | 方法引用与泛型推断 |
| `LambdaTypeInferenceDemo.java` | 12.2 | Lambda 类型推断 |
| `ComparatorGenericDemo.java` | 12.3 | `Comparator.comparing` 链 |
| `CollectorsGenericDemo.java` | 12.4 | `groupingBy` / `toMap` |
| `CompletableFutureGenericDemo.java` | 12.5 | `CompletableFuture<T>` 组合 |

---

### 单元测试 `src/test/java/`

| 文件 | 验证目标 | 对应 Demo |
|------|----------|-----------|
| `PecsPrincipleTest.java` | PECS copy / sum | `wildcards.PecsPrincipleDemo` |
| `TypeTokenTest.java` | Type Token 反射捕获 | `reflection.TypeReference` |
| `ErasureBehaviorTest.java` | 擦除后 Class 相同 | `erasure.RuntimeTypeLossDemo` |
| `HeterogeneousContainerTest.java` | 异构容器 put/get | `patterns.HeterogeneousContainerDemo` |
| `GenericRepositoryTest.java` | Repository 存取 | `patterns.GenericRepositoryDemo` |

---

### 文件类型图例

| 标记 | 含义 |
|------|------|
| Demo | 含 `main` 方法，可直接运行，含最佳实践/反例对比 |
| 支撑类 | 被多个 Demo 复用，或作为 Type Token 基类 |
| 入口 | 项目导航，非知识点示例 |
| 测试 | JUnit 4 单元测试，验证核心行为 |

---

### 快速定位：专业级必学文件

| 优先级 | 文件 | 原因 |
|--------|------|------|
| P0 | `wildcards/PecsPrincipleDemo.java` | API 设计核心，PECS 原则 |
| P0 | `reflection/TypeTokenDemo.java` | 框架级 Type Token |
| P0 | `patterns/HeterogeneousContainerDemo.java` | Effective Java 经典模式 |
| P1 | `erasure/ErasureRulesDemo.java` | 理解编译器行为 |
| P1 | `patterns/SelfTypeBuilderDemo.java` | Builder 自类型返回 |
| P1 | `patterns/GenericRepositoryDemo.java` | 企业分层泛型设计 |
| P2 | 其余章节 Demo | 按 01→12 顺序系统学习 |

