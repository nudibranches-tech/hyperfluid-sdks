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
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * One chat conversation in the list.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class AiAgentSessionSummary {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("id")
    private UUID id;

    @JsonProperty("interface")
    private String interface_;

    @JsonProperty("last_activity_at")
    private OffsetDateTime lastActivityAt;

    @JsonProperty("title")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> title = JsonField.missing();

    @JsonProperty("turns")
    private Long turns;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private AiAgentSessionSummary() {}

    private AiAgentSessionSummary(Builder builder) {
        this.createdAt = builder.createdAt;
        this.id = builder.id;
        this.interface_ = builder.interface_;
        this.lastActivityAt = builder.lastActivityAt;
        this.title = builder.title;
        this.turns = builder.turns;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code AiAgentSessionSummary}.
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
        builder.createdAt = createdAt;
        builder.id = id;
        builder.interface_ = interface_;
        builder.lastActivityAt = lastActivityAt;
        builder.title = title;
        builder.turns = turns;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code created_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime createdAt() {
        return Utils.required(createdAt, "created_at");
    }

    /**
     * The {@code id} property.
     *
     * @return the value, never null
     */
    public UUID id() {
        return Utils.required(id, "id");
    }

    /**
     * Always <code>web</code> on this endpoint — carried through from the agent rather than
     * stripped, so a client can assert it.
     *
     * @return the value, never null
     */
    public String interface_() {
        return Utils.required(interface_, "interface");
    }

    /**
     * The {@code last_activity_at} property.
     *
     * @return the value, never null
     */
    public OffsetDateTime lastActivityAt() {
        return Utils.required(lastActivityAt, "last_activity_at");
    }

    /**
     * The opening question, or the mail subject for a thread. Absent for a conversation that has
     * not been titled yet.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> title() {
        return title.asOptional();
    }

    /**
     * Messages stored, counting both sides.
     *
     * @return the value, never null
     */
    public Long turns() {
        return Utils.required(turns, "turns");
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
        AiAgentSessionSummary that = (AiAgentSessionSummary) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(id, that.id)
                && Objects.equals(interface_, that.interface_)
                && Objects.equals(lastActivityAt, that.lastActivityAt)
                && Objects.equals(title, that.title)
                && Objects.equals(turns, that.turns)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt, id, interface_, lastActivityAt, title, turns, additionalProperties);
    }

    @Override
    public String toString() {
        return "AiAgentSessionSummary{"
                + "createdAt="
                + createdAt
                + ", id="
                + id
                + ", interface_="
                + interface_
                + ", lastActivityAt="
                + lastActivityAt
                + ", title="
                + title
                + ", turns="
                + turns
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link AiAgentSessionSummary}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private UUID id;
        private String interface_;
        private OffsetDateTime lastActivityAt;
        private JsonField<String> title = JsonField.missing();
        private Long turns;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code created_at} property.
         *
         * @param createdAt the value
         * @return this builder
         */
        public Builder createdAt(OffsetDateTime createdAt) {
            this.createdAt = createdAt;
            return this;
        }

        /**
         * The {@code id} property.
         *
         * @param id the value
         * @return this builder
         */
        public Builder id(UUID id) {
            this.id = id;
            return this;
        }

        /**
         * Always <code>web</code> on this endpoint — carried through from the agent rather than
         * stripped, so a client can assert it.
         *
         * @param interface_ the value
         * @return this builder
         */
        public Builder interface_(String interface_) {
            this.interface_ = interface_;
            return this;
        }

        /**
         * The {@code last_activity_at} property.
         *
         * @param lastActivityAt the value
         * @return this builder
         */
        public Builder lastActivityAt(OffsetDateTime lastActivityAt) {
            this.lastActivityAt = lastActivityAt;
            return this;
        }

        /**
         * The opening question, or the mail subject for a thread. Absent for a conversation that
         * has not been titled yet.
         *
         * @param title the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder title(String title) {
            this.title = JsonField.ofNullable(title);
            return this;
        }

        /**
         * Messages stored, counting both sides.
         *
         * @param turns the value
         * @return this builder
         */
        public Builder turns(Long turns) {
            this.turns = turns;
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
         * The {@code AiAgentSessionSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public AiAgentSessionSummary build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(id, "id");
            Utils.checkRequired(interface_, "interface");
            Utils.checkRequired(lastActivityAt, "last_activity_at");
            Utils.checkRequired(turns, "turns");
            return new AiAgentSessionSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code AiAgentSessionSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static AiAgentSessionSummary fromJson(String json) {
        return Utils.parse(json, AiAgentSessionSummary.class);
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
