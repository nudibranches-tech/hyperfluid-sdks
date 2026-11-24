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
 * <code>GET /volume-backup-alignment</code>: which of the forge's points its database can come back
 * to.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ForgeAlignmentResponse {
    @JsonProperty("covered")
    private List<String> covered;

    @JsonProperty("database_name")
    private String databaseName;

    @JsonProperty("proposed")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> proposed = JsonField.missing();

    @JsonProperty("window_end")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> windowEnd = JsonField.missing();

    @JsonProperty("window_start")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> windowStart = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ForgeAlignmentResponse() {}

    private ForgeAlignmentResponse(Builder builder) {
        this.covered = Utils.copyList(builder.covered);
        this.databaseName = builder.databaseName;
        this.proposed = builder.proposed;
        this.windowEnd = builder.windowEnd;
        this.windowStart = builder.windowStart;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ForgeAlignmentResponse}.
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
        builder.covered = Utils.mutableList(covered);
        builder.databaseName = databaseName;
        builder.proposed = proposed;
        builder.windowEnd = windowEnd;
        builder.windowStart = windowStart;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The completed points of the forge's volume whose time the archive reaches.
     *
     * @return the value, never null
     */
    public List<String> covered() {
        return Utils.required(covered, "covered");
    }

    /**
     * The {@code database_name} property.
     *
     * @return the value, never null
     */
    public String databaseName() {
        return Utils.required(databaseName, "database_name");
    }

    /**
     * The newest of them.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> proposed() {
        return proposed.asOptional();
    }

    /**
     * The latest: now while archiving is healthy, else the last base backup.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> windowEnd() {
        return windowEnd.asOptional();
    }

    /**
     * The earliest instant the database's archive replays to; <code>null</code> when it holds
     * nothing.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> windowStart() {
        return windowStart.asOptional();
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
        ForgeAlignmentResponse that = (ForgeAlignmentResponse) o;
        return Objects.equals(covered, that.covered)
                && Objects.equals(databaseName, that.databaseName)
                && Objects.equals(proposed, that.proposed)
                && Objects.equals(windowEnd, that.windowEnd)
                && Objects.equals(windowStart, that.windowStart)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                covered, databaseName, proposed, windowEnd, windowStart, additionalProperties);
    }

    @Override
    public String toString() {
        return "ForgeAlignmentResponse{"
                + "covered="
                + covered
                + ", databaseName="
                + databaseName
                + ", proposed="
                + proposed
                + ", windowEnd="
                + windowEnd
                + ", windowStart="
                + windowStart
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ForgeAlignmentResponse}. */
    public static final class Builder {
        private List<String> covered;
        private String databaseName;
        private JsonField<String> proposed = JsonField.missing();
        private JsonField<OffsetDateTime> windowEnd = JsonField.missing();
        private JsonField<OffsetDateTime> windowStart = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The completed points of the forge's volume whose time the archive reaches.
         *
         * @param covered the value
         * @return this builder
         */
        public Builder covered(List<String> covered) {
            this.covered = Utils.mutableList(covered);
            return this;
        }

        /**
         * Adds an item to {@code covered}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addCoveredItem(String item) {
            if (this.covered == null) {
                this.covered = new ArrayList<>();
            }
            this.covered.add(item);
            return this;
        }

        /**
         * The {@code database_name} property.
         *
         * @param databaseName the value
         * @return this builder
         */
        public Builder databaseName(String databaseName) {
            this.databaseName = databaseName;
            return this;
        }

        /**
         * The newest of them.
         *
         * @param proposed the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder proposed(String proposed) {
            this.proposed = JsonField.ofNullable(proposed);
            return this;
        }

        /**
         * The latest: now while archiving is healthy, else the last base backup.
         *
         * @param windowEnd the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder windowEnd(OffsetDateTime windowEnd) {
            this.windowEnd = JsonField.ofNullable(windowEnd);
            return this;
        }

        /**
         * The earliest instant the database's archive replays to; <code>null</code> when it holds
         * nothing.
         *
         * @param windowStart the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder windowStart(OffsetDateTime windowStart) {
            this.windowStart = JsonField.ofNullable(windowStart);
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
         * The {@code ForgeAlignmentResponse}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ForgeAlignmentResponse build() {
            Utils.checkRequired(covered, "covered");
            Utils.checkRequired(databaseName, "database_name");
            return new ForgeAlignmentResponse(this);
        }
    }

    /**
     * Parse {@code json} as {@code ForgeAlignmentResponse}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ForgeAlignmentResponse fromJson(String json) {
        return Utils.parse(json, ForgeAlignmentResponse.class);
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
