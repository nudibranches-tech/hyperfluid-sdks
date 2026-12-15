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

/**
 * One thing the environment still needs before an app goes from a need to a running build.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ReadinessItem {
    @JsonProperty("blocking")
    private Boolean blocking;

    @JsonProperty("can_fix")
    private Boolean canFix;

    @JsonProperty("checked_at")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<OffsetDateTime> checkedAt = JsonField.missing();

    @JsonProperty("code")
    private String code;

    @JsonProperty("fix")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<ReadinessFix> fix = JsonField.missing();

    @JsonProperty("text")
    private String text;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ReadinessItem() {}

    private ReadinessItem(Builder builder) {
        this.blocking = builder.blocking;
        this.canFix = builder.canFix;
        this.checkedAt = builder.checkedAt;
        this.code = builder.code;
        this.fix = builder.fix;
        this.text = builder.text;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ReadinessItem}.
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
        builder.blocking = blocking;
        builder.canFix = canFix;
        builder.checkedAt = checkedAt;
        builder.code = code;
        builder.fix = fix;
        builder.text = text;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Starting is pointless while it holds: no app could be built.
     *
     * @return the value, never null
     */
    public Boolean blocking() {
        return Utils.required(blocking, "blocking");
    }

    /**
     * The caller may fix it themselves, at <code>fix</code>. Otherwise they ask an administrator.
     *
     * @return the value, never null
     */
    public Boolean canFix() {
        return Utils.required(canFix, "can_fix");
    }

    /**
     * When the model was last checked, for a model item.
     *
     * @return the value, empty when unset or null
     */
    public Optional<OffsetDateTime> checkedAt() {
        return checkedAt.asOptional();
    }

    /**
     * <code>model_not_configured</code>, <code>model_auth_failed</code>, <code>model_secret_missing
     * </code>, <code>model_not_ready</code>, <code>model_unsupported</code>, <code>model_unchecked
     * </code>, <code>forge_missing</code>, <code>forge_unchecked</code>, <code>
     * workstation_permission_missing</code>, <code>runner_permission_missing</code>, <code>
     * rights_unchecked</code>, <code>unavailable</code>…
     *
     * @return the value, never null
     */
    public String code() {
        return Utils.required(code, "code");
    }

    /**
     * The {@code fix} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<ReadinessFix> fix() {
        return fix.asOptional();
    }

    /**
     * The plain sentence, in English: the console says its own, by code.
     *
     * @return the value, never null
     */
    public String text() {
        return Utils.required(text, "text");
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
        ReadinessItem that = (ReadinessItem) o;
        return Objects.equals(blocking, that.blocking)
                && Objects.equals(canFix, that.canFix)
                && Objects.equals(checkedAt, that.checkedAt)
                && Objects.equals(code, that.code)
                && Objects.equals(fix, that.fix)
                && Objects.equals(text, that.text)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(blocking, canFix, checkedAt, code, fix, text, additionalProperties);
    }

    @Override
    public String toString() {
        return "ReadinessItem{"
                + "blocking="
                + blocking
                + ", canFix="
                + canFix
                + ", checkedAt="
                + checkedAt
                + ", code="
                + code
                + ", fix="
                + fix
                + ", text="
                + text
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ReadinessItem}. */
    public static final class Builder {
        private Boolean blocking;
        private Boolean canFix;
        private JsonField<OffsetDateTime> checkedAt = JsonField.missing();
        private String code;
        private JsonField<ReadinessFix> fix = JsonField.missing();
        private String text;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Starting is pointless while it holds: no app could be built.
         *
         * @param blocking the value
         * @return this builder
         */
        public Builder blocking(Boolean blocking) {
            this.blocking = blocking;
            return this;
        }

        /**
         * The caller may fix it themselves, at <code>fix</code>. Otherwise they ask an
         * administrator.
         *
         * @param canFix the value
         * @return this builder
         */
        public Builder canFix(Boolean canFix) {
            this.canFix = canFix;
            return this;
        }

        /**
         * When the model was last checked, for a model item.
         *
         * @param checkedAt the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder checkedAt(OffsetDateTime checkedAt) {
            this.checkedAt = JsonField.ofNullable(checkedAt);
            return this;
        }

        /**
         * <code>model_not_configured</code>, <code>model_auth_failed</code>, <code>
         * model_secret_missing</code>, <code>model_not_ready</code>, <code>model_unsupported</code>
         * , <code>model_unchecked</code>, <code>forge_missing</code>, <code>forge_unchecked</code>,
         * <code>workstation_permission_missing</code>, <code>runner_permission_missing</code>,
         * <code>rights_unchecked</code>, <code>unavailable</code>…
         *
         * @param code the value
         * @return this builder
         */
        public Builder code(String code) {
            this.code = code;
            return this;
        }

        /**
         * The {@code fix} property.
         *
         * @param fix the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder fix(ReadinessFix fix) {
            this.fix = JsonField.ofNullable(fix);
            return this;
        }

        /**
         * The plain sentence, in English: the console says its own, by code.
         *
         * @param text the value
         * @return this builder
         */
        public Builder text(String text) {
            this.text = text;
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
         * The {@code ReadinessItem}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ReadinessItem build() {
            Utils.checkRequired(blocking, "blocking");
            Utils.checkRequired(canFix, "can_fix");
            Utils.checkRequired(code, "code");
            Utils.checkRequired(text, "text");
            return new ReadinessItem(this);
        }
    }

    /**
     * Parse {@code json} as {@code ReadinessItem}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ReadinessItem fromJson(String json) {
        return Utils.parse(json, ReadinessItem.class);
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
