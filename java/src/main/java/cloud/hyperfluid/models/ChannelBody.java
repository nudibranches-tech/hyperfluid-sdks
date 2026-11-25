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
public final class ChannelBody {
    @JsonProperty("enabled")
    private Boolean enabled;

    @JsonProperty("kind")
    private ChannelKind kind;

    @JsonProperty("matrix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<MatrixChannelBody> matrix = JsonField.missing();

    @JsonProperty("name")
    private String name;

    @JsonProperty("recipients")
    private List<String> recipients;

    @JsonProperty("url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> url = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ChannelBody() {}

    private ChannelBody(Builder builder) {
        this.enabled = builder.enabled;
        this.kind = builder.kind;
        this.matrix = builder.matrix;
        this.name = builder.name;
        this.recipients = Utils.copyList(builder.recipients);
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ChannelBody}.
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
        builder.enabled = enabled;
        builder.kind = kind;
        builder.matrix = matrix;
        builder.name = name;
        builder.recipients = Utils.mutableList(recipients);
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code enabled} property.
     *
     * @return the value, empty when unset
     */
    public Optional<Boolean> enabled() {
        return Optional.ofNullable(enabled);
    }

    /**
     * The {@code kind} property.
     *
     * @return the value, never null
     */
    public ChannelKind kind() {
        return Utils.required(kind, "kind");
    }

    /**
     * The {@code matrix} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<MatrixChannelBody> matrix() {
        return matrix.asOptional();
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
     * The {@code recipients} property.
     *
     * @return the value, empty when unset
     */
    public Optional<List<String>> recipients() {
        return Optional.ofNullable(recipients);
    }

    /**
     * Webhook kinds only, rejected for email. Required on create; on update, omitting it keeps the
     * stored URL — reads never return it in full, so a caller cannot echo it back.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> url() {
        return url.asOptional();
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
        ChannelBody that = (ChannelBody) o;
        return Objects.equals(enabled, that.enabled)
                && Objects.equals(kind, that.kind)
                && Objects.equals(matrix, that.matrix)
                && Objects.equals(name, that.name)
                && Objects.equals(recipients, that.recipients)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(enabled, kind, matrix, name, recipients, url, additionalProperties);
    }

    @Override
    public String toString() {
        return "ChannelBody{"
                + "enabled="
                + enabled
                + ", kind="
                + kind
                + ", matrix="
                + matrix
                + ", name="
                + name
                + ", recipients="
                + recipients
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ChannelBody}. */
    public static final class Builder {
        private Boolean enabled;
        private ChannelKind kind;
        private JsonField<MatrixChannelBody> matrix = JsonField.missing();
        private String name;
        private List<String> recipients;
        private JsonField<String> url = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code enabled} property.
         *
         * @param enabled the value
         * @return this builder
         */
        public Builder enabled(Boolean enabled) {
            this.enabled = enabled;
            return this;
        }

        /**
         * The {@code kind} property.
         *
         * @param kind the value
         * @return this builder
         */
        public Builder kind(ChannelKind kind) {
            this.kind = kind;
            return this;
        }

        /**
         * The {@code matrix} property.
         *
         * @param matrix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder matrix(MatrixChannelBody matrix) {
            this.matrix = JsonField.ofNullable(matrix);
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
         * The {@code recipients} property.
         *
         * @param recipients the value
         * @return this builder
         */
        public Builder recipients(List<String> recipients) {
            this.recipients = Utils.mutableList(recipients);
            return this;
        }

        /**
         * Adds an item to {@code recipients}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addRecipientsItem(String item) {
            if (this.recipients == null) {
                this.recipients = new ArrayList<>();
            }
            this.recipients.add(item);
            return this;
        }

        /**
         * Webhook kinds only, rejected for email. Required on create; on update, omitting it keeps
         * the stored URL — reads never return it in full, so a caller cannot echo it back.
         *
         * @param url the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder url(String url) {
            this.url = JsonField.ofNullable(url);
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
         * The {@code ChannelBody}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ChannelBody build() {
            Utils.checkRequired(kind, "kind");
            Utils.checkRequired(name, "name");
            return new ChannelBody(this);
        }
    }

    /**
     * Parse {@code json} as {@code ChannelBody}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ChannelBody fromJson(String json) {
        return Utils.parse(json, ChannelBody.class);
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
