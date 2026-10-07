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

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateBackupTargetCrdRequestBody {
    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("insecure")
    private Boolean insecure;

    @JsonProperty("name")
    private String name;

    @JsonProperty("retention_days")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Integer> retentionDays = JsonField.missing();

    @JsonProperty("source")
    private BackupTargetSourceRequest source;

    @JsonProperty("tags")
    private List<String> tags;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateBackupTargetCrdRequestBody() {}

    private CreateBackupTargetCrdRequestBody(Builder builder) {
        this.description = builder.description;
        this.insecure = builder.insecure;
        this.name = builder.name;
        this.retentionDays = builder.retentionDays;
        this.source = builder.source;
        this.tags = Utils.copyList(builder.tags);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateBackupTargetCrdRequestBody}.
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
        builder.description = description;
        builder.insecure = insecure;
        builder.name = name;
        builder.retentionDays = retentionDays;
        builder.source = source;
        builder.tags = Utils.mutableList(tags);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Optional description (DB-only, not stored in CRD)
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Skip TLS certificate verification when probing the S3 endpoint. Intended for development
     * (self-signed certs). Defaults to false. Ignored for <code>internal</code> source —
     * credentials resolved from OrgStorage go to a cluster-local plaintext RGW endpoint.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> insecure() {
        return Optional.ofNullable(insecure);
    }

    /**
     * Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a
     * hyphen.
     *
     * @return the value, never null
     */
    public String name() {
        return Utils.required(name, "name");
    }

    /**
     * Days of backups and WAL archives to keep before expiring them, 1..=35. Omitted means the
     * platform default (7 days).
     *
     * @return the value, empty when unset or null
     */
    public Optional<Integer> retentionDays() {
        return retentionDays.asOptional();
    }

    /**
     * The {@code source} property.
     *
     * @return the value, never null
     */
    public BackupTargetSourceRequest source() {
        return Utils.required(source, "source");
    }

    /**
     * User-defined tags (DB-only, not stored in CRD)
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> tags() {
        return Optional.ofNullable(tags);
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
        CreateBackupTargetCrdRequestBody that = (CreateBackupTargetCrdRequestBody) o;
        return Objects.equals(description, that.description)
                && Objects.equals(insecure, that.insecure)
                && Objects.equals(name, that.name)
                && Objects.equals(retentionDays, that.retentionDays)
                && Objects.equals(source, that.source)
                && Objects.equals(tags, that.tags)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                description, insecure, name, retentionDays, source, tags, additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateBackupTargetCrdRequestBody{"
                + "description="
                + description
                + ", insecure="
                + insecure
                + ", name="
                + name
                + ", retentionDays="
                + retentionDays
                + ", source="
                + source
                + ", tags="
                + tags
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateBackupTargetCrdRequestBody}. */
    public static final class Builder {
        private JsonField<String> description = JsonField.missing();
        private Boolean insecure;
        private String name;
        private JsonField<Integer> retentionDays = JsonField.missing();
        private BackupTargetSourceRequest source;
        private List<String> tags;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Optional description (DB-only, not stored in CRD)
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Skip TLS certificate verification when probing the S3 endpoint. Intended for development
         * (self-signed certs). Defaults to false. Ignored for <code>internal</code> source —
         * credentials resolved from OrgStorage go to a cluster-local plaintext RGW endpoint.
         *
         * @param insecure the value
         * @return this builder
         */
        public Builder insecure(Boolean insecure) {
            this.insecure = insecure;
            return this;
        }

        /**
         * Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end
         * with a hyphen.
         *
         * @param name the value
         * @return this builder
         */
        public Builder name(String name) {
            this.name = name;
            return this;
        }

        /**
         * Days of backups and WAL archives to keep before expiring them, 1..=35. Omitted means the
         * platform default (7 days).
         *
         * @param retentionDays the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder retentionDays(Integer retentionDays) {
            this.retentionDays = JsonField.ofNullable(retentionDays);
            return this;
        }

        /**
         * The {@code source} property.
         *
         * @param source the value
         * @return this builder
         */
        public Builder source(BackupTargetSourceRequest source) {
            this.source = source;
            return this;
        }

        /**
         * User-defined tags (DB-only, not stored in CRD)
         *
         * @param tags the value
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = Utils.mutableList(tags);
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            if (this.tags == null) {
                this.tags = new ArrayList<>();
            }
            this.tags.add(item);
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
         * The {@code CreateBackupTargetCrdRequestBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateBackupTargetCrdRequestBody build() {
            Utils.checkRequired(name, "name");
            Utils.checkRequired(source, "source");
            return new CreateBackupTargetCrdRequestBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateBackupTargetCrdRequestBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateBackupTargetCrdRequestBody fromJson(String json) {
        return Utils.parse(json, CreateBackupTargetCrdRequestBody.class);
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
