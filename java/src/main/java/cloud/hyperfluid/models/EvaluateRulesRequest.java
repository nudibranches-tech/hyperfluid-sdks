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
 * The version to evaluate: a draft of the creation flow (a version card), or a Change.
 *
 * <p>One of the variants below, told apart by {@code from}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "from",
        visible = true,
        defaultImpl = EvaluateRulesRequest.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = EvaluateRulesRequest.Draft.class, name = "draft"),
    @JsonSubTypes.Type(value = EvaluateRulesRequest.Change.class, name = "change")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class EvaluateRulesRequest {

    private EvaluateRulesRequest() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code from} value
     */
    @JsonProperty("from")
    public abstract String from();

    /**
     * Whether this is the {@code draft} variant.
     *
     * @return whether it is
     */
    public final boolean isDraft() {
        return this instanceof Draft;
    }

    /**
     * This value as the {@code draft} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Draft asDraft() {
        if (this instanceof Draft) {
            return (Draft) this;
        }
        throw new IllegalStateException("not the draft variant: " + from());
    }

    /**
     * Whether this is the {@code change} variant.
     *
     * @return whether it is
     */
    public final boolean isChange() {
        return this instanceof Change;
    }

    /**
     * This value as the {@code change} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final Change asChange() {
        if (this instanceof Change) {
            return (Change) this;
        }
        throw new IllegalStateException("not the change variant: " + from());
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
        throw new IllegalStateException("not a known variant: " + from());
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
         * Visits the {@code draft} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitDraft(EvaluateRulesRequestDraftVariant value);

        /**
         * Visits the {@code change} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitChange(EvaluateRulesRequestChangeVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown EvaluateRulesRequest variant: " + value.from());
        }
    }

    /**
     * Parse {@code json} as {@code EvaluateRulesRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static EvaluateRulesRequest fromJson(String json) {
        return Utils.parse(json, EvaluateRulesRequest.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code draft} variant. */
    @JsonTypeName("draft")
    public static final class Draft extends EvaluateRulesRequest {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "from", allowSetters = true)
        private EvaluateRulesRequestDraftVariant data;

        private Draft() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Draft(EvaluateRulesRequestDraftVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Draft of(EvaluateRulesRequestDraftVariant data) {
            return new Draft(data);
        }

        @Override
        @JsonProperty("from")
        public String from() {
            return "draft";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public EvaluateRulesRequestDraftVariant data() {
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
            Draft that = (Draft) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Draft{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitDraft(data);
        }
    }

    /** The {@code change} variant. */
    @JsonTypeName("change")
    public static final class Change extends EvaluateRulesRequest {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "from", allowSetters = true)
        private EvaluateRulesRequestChangeVariant data;

        private Change() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public Change(EvaluateRulesRequestChangeVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static Change of(EvaluateRulesRequestChangeVariant data) {
            return new Change(data);
        }

        @Override
        @JsonProperty("from")
        public String from() {
            return "change";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public EvaluateRulesRequestChangeVariant data() {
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
            Change that = (Change) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "Change{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitChange(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends EvaluateRulesRequest {
        @JsonProperty("from")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("from")
        public String from() {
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
