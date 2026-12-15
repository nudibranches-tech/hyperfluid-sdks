// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What <code>GET …/products/{id}/architecture</code> answers.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class Architecture {
    @JsonProperty("before")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArchitectureFacts> before = JsonField.missing();

    @JsonProperty("change")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ChangeRef> change = JsonField.missing();

    @JsonProperty("deployments")
    private List<ArchDeployment> deployments;

    @JsonProperty("facts")
    private ArchitectureFacts facts;

    @JsonProperty("guardrails")
    private List<InvariantResult> guardrails;

    @JsonProperty("guardrails_from")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ChangeRef> guardrailsFrom = JsonField.missing();

    @JsonProperty("version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> version = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private Architecture() {}

    private Architecture(Builder builder) {
        this.before = builder.before;
        this.change = builder.change;
        this.deployments = Utils.copyList(builder.deployments);
        this.facts = builder.facts;
        this.guardrails = Utils.copyList(builder.guardrails);
        this.guardrailsFrom = builder.guardrailsFrom;
        this.version = builder.version;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code Architecture}.
     *
     * @return a new builder
     */
    public static Builder builder() {
        return new Builder();
    }

    /**
     * A builder starting from this value.
     *
     * @return a new builder
     */
    public Builder toBuilder() {
        Builder builder = new Builder();
        builder.before = before;
        builder.change = change;
        builder.deployments = Utils.mutableList(deployments);
        builder.facts = facts;
        builder.guardrails = Utils.mutableList(guardrails);
        builder.guardrailsFrom = guardrailsFrom;
        builder.version = version;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code before} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ArchitectureFacts> before() {
        return before.asOptional();
    }

    /**
     * The {@code change} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ChangeRef> change() {
        return change.asOptional();
    }

    /**
     * The {@code deployments} property.
     *
     * @return the value, never null
     */
    public List<ArchDeployment> deployments() {
        return Utils.required(deployments, "deployments");
    }

    /**
     * The {@code facts} property.
     *
     * @return the value, never null
     */
    public ArchitectureFacts facts() {
        return Utils.required(facts, "facts");
    }

    /**
     * The Guardrails of the Plan of the Change that made this version, or of the Change asked.
     *
     * @return the value, never null
     */
    public List<InvariantResult> guardrails() {
        return Utils.required(guardrails, "guardrails");
    }

    /**
     * The {@code guardrails_from} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ChangeRef> guardrailsFrom() {
        return guardrailsFrom.asOptional();
    }

    /**
     * The Spec version read; absent for a Change.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> version() {
        return version.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        return Collections.unmodifiableMap(additionalProperties);
    }

    @JsonAnyGetter
    private Map<String, JsonNode> anyProperties() {
        return additionalProperties;
    }

    @JsonAnySetter
    private void putAnyProperty(String name, JsonNode value) {
        additionalProperties.put(name, value);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || getClass() != o.getClass()) {
            return false;
        }
        Architecture that = (Architecture) o;
        return Objects.equals(before, that.before)
                && Objects.equals(change, that.change)
                && Objects.equals(deployments, that.deployments)
                && Objects.equals(facts, that.facts)
                && Objects.equals(guardrails, that.guardrails)
                && Objects.equals(guardrailsFrom, that.guardrailsFrom)
                && Objects.equals(version, that.version)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                before,
                change,
                deployments,
                facts,
                guardrails,
                guardrailsFrom,
                version,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "Architecture{"
                + "before="
                + before
                + ", change="
                + change
                + ", deployments="
                + deployments
                + ", facts="
                + facts
                + ", guardrails="
                + guardrails
                + ", guardrailsFrom="
                + guardrailsFrom
                + ", version="
                + version
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link Architecture}. */
    public static final class Builder {
        private JsonField<ArchitectureFacts> before = JsonField.missing();
        private JsonField<ChangeRef> change = JsonField.missing();
        private List<ArchDeployment> deployments;
        private ArchitectureFacts facts;
        private List<InvariantResult> guardrails;
        private JsonField<ChangeRef> guardrailsFrom = JsonField.missing();
        private JsonField<Integer> version = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code before} property.
         *
         * @param before the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder before(ArchitectureFacts before) {
            this.before = JsonField.ofNullable(before);
            return this;
        }

        /**
         * The {@code change} property.
         *
         * @param change the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder change(ChangeRef change) {
            this.change = JsonField.ofNullable(change);
            return this;
        }

        /**
         * The {@code deployments} property.
         *
         * @param deployments the value
         * @return this builder
         */
        public Builder deployments(List<ArchDeployment> deployments) {
            this.deployments = Utils.mutableList(deployments);
            return this;
        }

        /**
         * Adds an item to {@code deployments}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDeploymentsItem(ArchDeployment item) {
            if (this.deployments == null) {
                this.deployments = new ArrayList<>();
            }
            this.deployments.add(item);
            return this;
        }

        /**
         * The {@code facts} property.
         *
         * @param facts the value
         * @return this builder
         */
        public Builder facts(ArchitectureFacts facts) {
            this.facts = facts;
            return this;
        }

        /**
         * The Guardrails of the Plan of the Change that made this version, or of the Change asked.
         *
         * @param guardrails the value
         * @return this builder
         */
        public Builder guardrails(List<InvariantResult> guardrails) {
            this.guardrails = Utils.mutableList(guardrails);
            return this;
        }

        /**
         * Adds an item to {@code guardrails}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addGuardrailsItem(InvariantResult item) {
            if (this.guardrails == null) {
                this.guardrails = new ArrayList<>();
            }
            this.guardrails.add(item);
            return this;
        }

        /**
         * The {@code guardrails_from} property.
         *
         * @param guardrailsFrom the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder guardrailsFrom(ChangeRef guardrailsFrom) {
            this.guardrailsFrom = JsonField.ofNullable(guardrailsFrom);
            return this;
        }

        /**
         * The Spec version read; absent for a Change.
         *
         * @param version the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder version(Integer version) {
            this.version = JsonField.ofNullable(version);
            return this;
        }

        /**
         * A property the SDK does not know, sent along.
         *
         * @param name the property name
         * @param value the JSON value
         * @return this builder
         */
        public Builder putAdditionalProperty(String name, JsonNode value) {
            additionalProperties.put(name, value);
            return this;
        }

        /**
         * Properties the SDK does not know, sent along.
         *
         * @param additionalProperties the properties by name
         * @return this builder
         */
        public Builder putAllAdditionalProperties(Map<String, JsonNode> additionalProperties) {
            this.additionalProperties.putAll(additionalProperties);
            return this;
        }

        /**
         * Leaves out a property the SDK does not know.
         *
         * @param name the property name
         * @return this builder
         */
        public Builder removeAdditionalProperty(String name) {
            additionalProperties.remove(name);
            return this;
        }

        /**
         * The {@code Architecture}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public Architecture build() {
            Utils.checkRequired(deployments, "deployments");
            Utils.checkRequired(facts, "facts");
            Utils.checkRequired(guardrails, "guardrails");
            return new Architecture(this);
        }
    }

    /**
     * Parse {@code json} as {@code Architecture}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static Architecture fromJson(String json) {
        return Utils.parse(json, Architecture.class);
    }

    /**
     * This value as JSON.
     *
     * @return the JSON text
     */
    public String toJson() {
        return Utils.json(this);
    }
}
