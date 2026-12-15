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

import java.time.OffsetDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/**
 * What a product waits for: its next step whoever takes it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PortfolioWaiting {
    @JsonProperty("approvers")
    private List<ResolvedApprover> approvers;

    @JsonProperty("since")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> since = JsonField.missing();

    @JsonProperty("step")
    private NextStep step;

    @JsonProperty("who")
    private List<Assignee> who;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PortfolioWaiting() {}

    private PortfolioWaiting(Builder builder) {
        this.approvers = Utils.copyList(builder.approvers);
        this.since = builder.since;
        this.step = builder.step;
        this.who = Utils.copyList(builder.who);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PortfolioWaiting}.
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
        builder.approvers = Utils.mutableList(approvers);
        builder.since = since;
        builder.step = step;
        builder.who = Utils.mutableList(who);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * On <code>review</code>: who gives each approval the catalog's rules still ask, each once.
     *
     * @return the value, never null
     */
    public List<ResolvedApprover> approvers() {
        return Utils.required(approvers, "approvers");
    }

    /**
     * Since when it waits; absent when nothing records it.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> since() {
        return since.asOptional();
    }

    /**
     * The {@code step} property.
     *
     * @return the value, never null
     */
    public NextStep step() {
        return Utils.required(step, "step");
    }

    /**
     * Who must act (people and teams; the catalog's administrators are in <code>approvers</code>).
     *
     * @return the value, never null
     */
    public List<Assignee> who() {
        return Utils.required(who, "who");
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
        PortfolioWaiting that = (PortfolioWaiting) o;
        return Objects.equals(approvers, that.approvers)
                && Objects.equals(since, that.since)
                && Objects.equals(step, that.step)
                && Objects.equals(who, that.who)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(approvers, since, step, who, additionalProperties);
    }

    @Override
    public String toString() {
        return "PortfolioWaiting{"
                + "approvers="
                + approvers
                + ", since="
                + since
                + ", step="
                + step
                + ", who="
                + who
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PortfolioWaiting}. */
    public static final class Builder {
        private List<ResolvedApprover> approvers;
        private JsonField<OffsetDateTime> since = JsonField.missing();
        private NextStep step;
        private List<Assignee> who;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * On <code>review</code>: who gives each approval the catalog's rules still ask, each once.
         *
         * @param approvers the value
         * @return this builder
         */
        public Builder approvers(List<ResolvedApprover> approvers) {
            this.approvers = Utils.mutableList(approvers);
            return this;
        }

        /**
         * Adds an item to {@code approvers}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addApproversItem(ResolvedApprover item) {
            if (this.approvers == null) {
                this.approvers = new ArrayList<>();
            }
            this.approvers.add(item);
            return this;
        }

        /**
         * Since when it waits; absent when nothing records it.
         *
         * @param since the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder since(OffsetDateTime since) {
            this.since = JsonField.ofNullable(since);
            return this;
        }

        /**
         * The {@code step} property.
         *
         * @param step the value
         * @return this builder
         */
        public Builder step(NextStep step) {
            this.step = step;
            return this;
        }

        /**
         * Who must act (people and teams; the catalog's administrators are in <code>approvers
         * </code>).
         *
         * @param who the value
         * @return this builder
         */
        public Builder who(List<Assignee> who) {
            this.who = Utils.mutableList(who);
            return this;
        }

        /**
         * Adds an item to {@code who}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWhoItem(Assignee item) {
            if (this.who == null) {
                this.who = new ArrayList<>();
            }
            this.who.add(item);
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
         * The {@code PortfolioWaiting}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PortfolioWaiting build() {
            Utils.checkRequired(approvers, "approvers");
            Utils.checkRequired(step, "step");
            Utils.checkRequired(who, "who");
            return new PortfolioWaiting(this);
        }
    }

    /**
     * Parse {@code json} as {@code PortfolioWaiting}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PortfolioWaiting fromJson(String json) {
        return Utils.parse(json, PortfolioWaiting.class);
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
