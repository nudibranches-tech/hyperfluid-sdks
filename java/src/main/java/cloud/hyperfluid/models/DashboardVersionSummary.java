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
import com.fasterxml.jackson.databind.JsonNode;

import java.time.OffsetDateTime;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class DashboardVersionSummary {
    @JsonProperty("created_at")
    private OffsetDateTime createdAt;

    @JsonProperty("created_by")
    private UUID createdBy;

    @JsonProperty("name")
    private String name;

    @JsonProperty("version_no")
    private Integer versionNo;

    @JsonProperty("widget_count")
    private Long widgetCount;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private DashboardVersionSummary() {}

    private DashboardVersionSummary(Builder builder) {
        this.createdAt = builder.createdAt;
        this.createdBy = builder.createdBy;
        this.name = builder.name;
        this.versionNo = builder.versionNo;
        this.widgetCount = builder.widgetCount;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code DashboardVersionSummary}.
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
        builder.createdBy = createdBy;
        builder.name = name;
        builder.versionNo = versionNo;
        builder.widgetCount = widgetCount;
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
     * The {@code created_by} property.
     *
     * @return the value, never null
     */
    public UUID createdBy() {
        return Utils.required(createdBy, "created_by");
    }

    /**
     * The {@code name} property.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * The {@code version_no} property.
     *
     * @return the value, never null
     */
    public Integer versionNo() {
        return Utils.required(versionNo, "version_no");
    }

    /**
     * The {@code widget_count} property.
     *
     * @return the value, never null
     */
    public Long widgetCount() {
        return Utils.required(widgetCount, "widget_count");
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
        DashboardVersionSummary that = (DashboardVersionSummary) o;
        return Objects.equals(createdAt, that.createdAt)
                && Objects.equals(createdBy, that.createdBy)
                && Objects.equals(name, that.name)
                && Objects.equals(versionNo, that.versionNo)
                && Objects.equals(widgetCount, that.widgetCount)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                createdAt, createdBy, name, versionNo, widgetCount, additionalProperties);
    }

    @Override
    public String toString() {
        return "DashboardVersionSummary{"
                + "createdAt="
                + createdAt
                + ", createdBy="
                + createdBy
                + ", name="
                + name
                + ", versionNo="
                + versionNo
                + ", widgetCount="
                + widgetCount
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link DashboardVersionSummary}. */
    public static final class Builder {
        private OffsetDateTime createdAt;
        private UUID createdBy;
        private String name;
        private Integer versionNo;
        private Long widgetCount;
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
         * The {@code created_by} property.
         *
         * @param createdBy the value
         * @return this builder
         */
        public Builder createdBy(UUID createdBy) {
            this.createdBy = createdBy;
            return this;
        }

        /**
         * The {@code name} property.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * The {@code version_no} property.
         *
         * @param versionNo the value
         * @return this builder
         */
        public Builder versionNo(Integer versionNo) {
            this.versionNo = versionNo;
            return this;
        }

        /**
         * The {@code widget_count} property.
         *
         * @param widgetCount the value
         * @return this builder
         */
        public Builder widgetCount(Long widgetCount) {
            this.widgetCount = widgetCount;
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
         * The {@code DashboardVersionSummary}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public DashboardVersionSummary build() {
            Utils.checkRequired(createdAt, "created_at");
            Utils.checkRequired(createdBy, "created_by");
            Utils.checkRequired(name, "name");
            Utils.checkRequired(versionNo, "version_no");
            Utils.checkRequired(widgetCount, "widget_count");
            return new DashboardVersionSummary(this);
        }
    }

    /**
     * Parse {@code json} as {@code DashboardVersionSummary}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static DashboardVersionSummary fromJson(String json) {
        return Utils.parse(json, DashboardVersionSummary.class);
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
