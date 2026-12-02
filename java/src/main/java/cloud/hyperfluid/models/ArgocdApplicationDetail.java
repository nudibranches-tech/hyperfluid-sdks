// This file is @generated
package cloud.hyperfluid.models;

import cloud.hyperfluid.internal.JsonField;
import cloud.hyperfluid.internal.Unions;
import cloud.hyperfluid.internal.Utils;

import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.JsonNode;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ArgocdApplicationDetail {
    @JsonProperty("can_delete")
    private Boolean canDelete;

    @JsonProperty("last_sync")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArgocdLastSync> lastSync = JsonField.missing();

    @JsonProperty("notice")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArgocdNotice> notice = JsonField.missing();

    @JsonProperty("revision_override")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ArgocdRevisionOverride> revisionOverride = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ArgocdApplicationDetail() {}

    private ArgocdApplicationDetail(Builder builder) {
        this.canDelete = builder.canDelete;
        this.lastSync = builder.lastSync;
        this.notice = builder.notice;
        this.revisionOverride = builder.revisionOverride;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ArgocdApplicationDetail}.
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
        builder.canDelete = canDelete;
        builder.lastSync = lastSync;
        builder.notice = notice;
        builder.revisionOverride = revisionOverride;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The properties of {@link ArgocdApplicationSummary}, which this schema extends.
     *
     * @return the properties of this part
     */
    public ArgocdApplicationSummary argocdApplicationSummary() {
        return Unions.convert(additionalProperties, ArgocdApplicationSummary.class);
    }

    /**
     * Only a standalone application that is not read-only can be deleted.
     *
     * @return the value, never null
     */
    public Boolean canDelete() {
        return Utils.required(canDelete, "can_delete");
    }

    /**
     * The {@code last_sync} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ArgocdLastSync> lastSync() {
        return lastSync.asOptional();
    }

    /**
     * The {@code notice} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ArgocdNotice> notice() {
        return notice.asOptional();
    }

    /**
     * The {@code revision_override} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ArgocdRevisionOverride> revisionOverride() {
        return revisionOverride.asOptional();
    }

    /**
     * Properties this version of the SDK does not know, kept as received and sent back.
     *
     * @return the properties by name, unmodifiable
     */
    public Map<String, JsonNode> additionalProperties() {
        Map<String, JsonNode> unknown = new LinkedHashMap<>(additionalProperties);
        unknown.keySet().retainAll(argocdApplicationSummary().additionalProperties().keySet());
        return Collections.unmodifiableMap(unknown);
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
        ArgocdApplicationDetail that = (ArgocdApplicationDetail) o;
        return Objects.equals(canDelete, that.canDelete)
                && Objects.equals(lastSync, that.lastSync)
                && Objects.equals(notice, that.notice)
                && Objects.equals(revisionOverride, that.revisionOverride)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(canDelete, lastSync, notice, revisionOverride, additionalProperties);
    }

    @Override
    public String toString() {
        return "ArgocdApplicationDetail{"
                + "canDelete="
                + canDelete
                + ", lastSync="
                + lastSync
                + ", notice="
                + notice
                + ", revisionOverride="
                + revisionOverride
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ArgocdApplicationDetail}. */
    public static final class Builder {
        private Boolean canDelete;
        private JsonField<ArgocdLastSync> lastSync = JsonField.missing();
        private JsonField<ArgocdNotice> notice = JsonField.missing();
        private JsonField<ArgocdRevisionOverride> revisionOverride = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Sets the properties of {@link ArgocdApplicationSummary}, which this schema extends.
         *
         * @param argocdApplicationSummary the properties
         * @return this builder
         */
        public Builder argocdApplicationSummary(ArgocdApplicationSummary argocdApplicationSummary) {
            additionalProperties.putAll(Utils.properties(argocdApplicationSummary));
            return this;
        }

        /**
         * Only a standalone application that is not read-only can be deleted.
         *
         * @param canDelete the value
         * @return this builder
         */
        public Builder canDelete(Boolean canDelete) {
            this.canDelete = canDelete;
            return this;
        }

        /**
         * The {@code last_sync} property.
         *
         * @param lastSync the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder lastSync(ArgocdLastSync lastSync) {
            this.lastSync = JsonField.ofNullable(lastSync);
            return this;
        }

        /**
         * The {@code notice} property.
         *
         * @param notice the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder notice(ArgocdNotice notice) {
            this.notice = JsonField.ofNullable(notice);
            return this;
        }

        /**
         * The {@code revision_override} property.
         *
         * @param revisionOverride the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder revisionOverride(ArgocdRevisionOverride revisionOverride) {
            this.revisionOverride = JsonField.ofNullable(revisionOverride);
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
         * The {@code ArgocdApplicationDetail}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ArgocdApplicationDetail build() {
            Utils.checkRequired(canDelete, "can_delete");
            return new ArgocdApplicationDetail(this);
        }
    }

    /**
     * Parse {@code json} as {@code ArgocdApplicationDetail}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ArgocdApplicationDetail fromJson(String json) {
        return Utils.parse(json, ArgocdApplicationDetail.class);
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
