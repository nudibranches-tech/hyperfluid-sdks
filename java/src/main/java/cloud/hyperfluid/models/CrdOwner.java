// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;

/**
 * Who "owns" a CRD from the console's point of view — derived purely from metadata markers, never
 * from the CRD's spec. Useful to explain to the user what will happen when they delete it.
 *
 * <p>One of the variants below, told apart by {@code kind}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "kind",
        visible = true,
        defaultImpl = CrdOwner.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = CrdOwner.Ui.class, name = "ui"),
    @JsonSubTypes.Type(value = CrdOwner.Pipeline.class, name = "pipeline"),
    @JsonSubTypes.Type(value = CrdOwner.Gitops.class, name = "gitops"),
    @JsonSubTypes.Type(value = CrdOwner.Unknown.class, name = "unknown")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class CrdOwner {

    private CrdOwner() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code kind} value
     */
    @JsonProperty("kind")
    public abstract String kind();

    /**
     * Whether this is the {@code ui} variant.
     *
     * @return whether it is
     */
    public final boolean isUi() {
        return this instanceof Ui;
    }

    /**
     * This value as the {@code ui} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Ui asUi() {
        if (this instanceof Ui) {
            return (Ui) this;
        }
        throw new IllegalStateException("not the ui variant: " + kind());
    }

    /**
     * Whether this is the {@code pipeline} variant.
     *
     * @return whether it is
     */
    public final boolean isPipeline() {
        return this instanceof Pipeline;
    }

    /**
     * This value as the {@code pipeline} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Pipeline asPipeline() {
        if (this instanceof Pipeline) {
            return (Pipeline) this;
        }
        throw new IllegalStateException("not the pipeline variant: " + kind());
    }

    /**
     * Whether this is the {@code gitops} variant.
     *
     * @return whether it is
     */
    public final boolean isGitops() {
        return this instanceof Gitops;
    }

    /**
     * This value as the {@code gitops} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Gitops asGitops() {
        if (this instanceof Gitops) {
            return (Gitops) this;
        }
        throw new IllegalStateException("not the gitops variant: " + kind());
    }

    /**
     * Whether this is the {@code unknown} variant.
     *
     * @return whether it is
     */
    public final boolean isUnknown() {
        return this instanceof Unknown;
    }

    /**
     * This value as the {@code unknown} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unknown asUnknown() {
        if (this instanceof Unknown) {
            return (Unknown) this;
        }
        throw new IllegalStateException("not the unknown variant: " + kind());
    }

    /**
     * Whether this is a variant this version of the SDK does not know.
     *
     * @return whether it is
     */
    public final boolean isUnrecognized() {
        return this instanceof Unrecognized;
    }

    /**
     * This value as a variant this version of the SDK does not know.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Unrecognized asUnrecognized() {
        if (this instanceof Unrecognized) {
            return (Unrecognized) this;
        }
        throw new IllegalStateException("not a known variant: " + kind());
    }

    /**
     * Calls the method of {@code visitor} for this variant.
     *
     * @param <R> the result type
     * @param visitor the visitor
     * @return the result of the visitor
     */
    public abstract <R> R accept(Visitor<R> visitor);

    /**
     * A function of each variant, called by {@link #accept}.
     *
     * @param <R> the result type
     */
    public interface Visitor<R> {
        /**
         * Visits the {@code ui} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitUi(CrdOwnerUiVariant value);

        /**
         * Visits the {@code pipeline} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitPipeline(CrdOwnerPipelineVariant value);

        /**
         * Visits the {@code gitops} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitGitops(CrdOwnerGitopsVariant value);

        /**
         * Visits the {@code unknown} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitUnknown(CrdOwnerUnknownVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown CrdOwner variant: " + value.kind());
        }
    }

    /**
     * Parse {@code json} as {@code CrdOwner}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CrdOwner fromJson(String json) {
        return Utils.parse(json, CrdOwner.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code ui} variant. */
    @JsonTypeName("ui")
    public static final class Ui extends CrdOwner {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private CrdOwnerUiVariant data;

        private Ui() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Ui(CrdOwnerUiVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Ui of(CrdOwnerUiVariant data) {
            return new Ui(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "ui";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CrdOwnerUiVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Ui that = (Ui) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Ui{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUi(data);
        }
    }

    /** The {@code pipeline} variant. */
    @JsonTypeName("pipeline")
    public static final class Pipeline extends CrdOwner {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private CrdOwnerPipelineVariant data;

        private Pipeline() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Pipeline(CrdOwnerPipelineVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Pipeline of(CrdOwnerPipelineVariant data) {
            return new Pipeline(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "pipeline";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CrdOwnerPipelineVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Pipeline that = (Pipeline) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Pipeline{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitPipeline(data);
        }
    }

    /** The {@code gitops} variant. */
    @JsonTypeName("gitops")
    public static final class Gitops extends CrdOwner {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private CrdOwnerGitopsVariant data;

        private Gitops() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Gitops(CrdOwnerGitopsVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Gitops of(CrdOwnerGitopsVariant data) {
            return new Gitops(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "gitops";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CrdOwnerGitopsVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Gitops that = (Gitops) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Gitops{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitGitops(data);
        }
    }

    /** The {@code unknown} variant. */
    @JsonTypeName("unknown")
    public static final class Unknown extends CrdOwner {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "kind", allowSetters = true)
        private CrdOwnerUnknownVariant data;

        private Unknown() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Unknown(CrdOwnerUnknownVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Unknown of(CrdOwnerUnknownVariant data) {
            return new Unknown(data);
        }

        @Override
        @JsonProperty("kind")
        public String kind() {
            return "unknown";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public CrdOwnerUnknownVariant data() {
            return data;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unknown that = (Unknown) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Unknown{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends CrdOwner {
        @JsonProperty("kind")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("kind")
        public String kind() {
            return discriminator;
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitUnknown(this);
        }

        /**
         * Every other property of the variant.
         *
         * @return the properties by name, unmodifiable
         */
        @JsonAnyGetter
        public Map<String, JsonNode> properties() {
            return Collections.unmodifiableMap(properties);
        }

        @JsonAnySetter
        private void putProperty(String name, JsonNode value) {
            properties.put(name, value);
        }

        @Override
        public boolean equals(Object o) {
            if (this == o) {
                return true;
            }
            if (o == null || getClass() != o.getClass()) {
                return false;
            }
            Unrecognized that = (Unrecognized) o;
            return Objects.equals(discriminator, that.discriminator)
                    && Objects.equals(properties, that.properties);
        }

        @Override
        public int hashCode() {
            return Objects.hash(discriminator, properties);
        }

        @Override
        public String toString() {
            return "Unrecognized{"
                    + "discriminator="
                    + discriminator
                    + ", properties="
                    + properties
                    + "}";
        }
    }
}
