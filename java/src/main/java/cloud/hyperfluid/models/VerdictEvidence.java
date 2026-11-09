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
 * What a detector saw. Counts, the window and query fingerprint hashes only: never SQL text and
 * never table names.
 *
 * <p>One of the variants below, told apart by {@code rule}. A value this version of the SDK does
 * not know parses as {@link Unrecognized}, which keeps its properties.
 */
@JsonTypeInfo(
        use = JsonTypeInfo.Id.NAME,
        include = JsonTypeInfo.As.EXISTING_PROPERTY,
        property = "rule",
        visible = true,
        defaultImpl = VerdictEvidence.Unrecognized.class)
@JsonSubTypes({
    @JsonSubTypes.Type(value = VerdictEvidence.LoopingAgent.class, name = "looping_agent"),
    @JsonSubTypes.Type(value = VerdictEvidence.CatalogueSweep.class, name = "catalogue_sweep")
})
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public abstract class VerdictEvidence {

    private VerdictEvidence() {}

    /**
     * The discriminator value identifying this variant.
     *
     * @return the {@code rule} value
     */
    @JsonProperty("rule")
    public abstract String rule();

    /**
     * Whether this is the {@code looping_agent} variant.
     *
     * @return whether it is
     */
    public final boolean isLoopingAgent() {
        return this instanceof LoopingAgent;
    }

    /**
     * This value as the {@code looping_agent} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final LoopingAgent asLoopingAgent() {
        if (this instanceof LoopingAgent) {
            return (LoopingAgent) this;
        }
        throw new IllegalStateException("not the looping_agent variant: " + rule());
    }

    /**
     * Whether this is the {@code catalogue_sweep} variant.
     *
     * @return whether it is
     */
    public final boolean isCatalogueSweep() {
        return this instanceof CatalogueSweep;
    }

    /**
     * This value as the {@code catalogue_sweep} variant.
     *
     * @return the variant
     * @throws IllegalStateException if this is another variant
     */
    public final CatalogueSweep asCatalogueSweep() {
        if (this instanceof CatalogueSweep) {
            return (CatalogueSweep) this;
        }
        throw new IllegalStateException("not the catalogue_sweep variant: " + rule());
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
        throw new IllegalStateException("not a known variant: " + rule());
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
         * Visits the {@code looping_agent} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitLoopingAgent(VerdictEvidenceLoopingAgentVariant value);

        /**
         * Visits the {@code catalogue_sweep} variant.
         *
         * @param value the variant
         * @return the result
         */
        R visitCatalogueSweep(VerdictEvidenceCatalogueSweepVariant value);

        /**
         * Visits a variant this version of the SDK does not know.
         *
         * @param value the variant, with its properties
         * @return the result
         * @throws cloud.hyperfluid.exceptions.InvalidDataException unless overridden
         */
        default R visitUnknown(Unrecognized value) {
            throw new cloud.hyperfluid.exceptions.InvalidDataException(
                    "unknown VerdictEvidence variant: " + value.rule());
        }
    }

    /**
     * Parse {@code json} as {@code VerdictEvidence}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static VerdictEvidence fromJson(String json) {
        return Utils.parse(json, VerdictEvidence.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }

    /** The {@code looping_agent} variant. */
    @JsonTypeName("looping_agent")
    public static final class LoopingAgent extends VerdictEvidence {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "rule", allowSetters = true)
        private VerdictEvidenceLoopingAgentVariant data;

        private LoopingAgent() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public LoopingAgent(VerdictEvidenceLoopingAgentVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static LoopingAgent of(VerdictEvidenceLoopingAgentVariant data) {
            return new LoopingAgent(data);
        }

        @Override
        @JsonProperty("rule")
        public String rule() {
            return "looping_agent";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public VerdictEvidenceLoopingAgentVariant data() {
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
            LoopingAgent that = (LoopingAgent) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "LoopingAgent{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitLoopingAgent(data);
        }
    }

    /** The {@code catalogue_sweep} variant. */
    @JsonTypeName("catalogue_sweep")
    public static final class CatalogueSweep extends VerdictEvidence {
        @JsonUnwrapped
        @JsonIgnoreProperties(value = "rule", allowSetters = true)
        private VerdictEvidenceCatalogueSweepVariant data;

        private CatalogueSweep() {}

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         */
        public CatalogueSweep(VerdictEvidenceCatalogueSweepVariant data) {
            this.data = Objects.requireNonNull(data, "data");
        }

        /**
         * The variant holding {@code data}.
         *
         * @param data the value of the variant
         * @return the variant
         */
        public static CatalogueSweep of(VerdictEvidenceCatalogueSweepVariant data) {
            return new CatalogueSweep(data);
        }

        @Override
        @JsonProperty("rule")
        public String rule() {
            return "catalogue_sweep";
        }

        /**
         * The value of the variant.
         *
         * @return the value
         */
        public VerdictEvidenceCatalogueSweepVariant data() {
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
            CatalogueSweep that = (CatalogueSweep) o;
            return Objects.equals(data, that.data);
        }

        @Override
        public int hashCode() {
            return Objects.hash(data);
        }

        @Override
        public String toString() {
            return "CatalogueSweep{" + "data=" + data + "}";
        }

        @Override
        public <R> R accept(Visitor<R> visitor) {
            return visitor.visitCatalogueSweep(data);
        }
    }

    /** A variant this version of the SDK does not know. */
    public static final class Unrecognized extends VerdictEvidence {
        @JsonProperty("rule")
        private String discriminator;

        private final Map<String, JsonNode> properties = new LinkedHashMap<>();

        private Unrecognized() {}

        @Override
        @JsonProperty("rule")
        public String rule() {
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
