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

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.UUID;

/**
 * Opening a ticket. No <code>status</code> and no assignee by construction — both are decided by
 * the conversation and by the platform team, never by the form.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateSupportTicketRequest {
    @JsonProperty("body_markdown")
    private String bodyMarkdown;

    @JsonProperty("category")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TicketCategory> category = JsonField.missing();

    @JsonProperty("harbor_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> harborId = JsonField.missing();

    @JsonProperty("hyperfluid_version")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> hyperfluidVersion = JsonField.missing();

    @JsonProperty("locale")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> locale = JsonField.missing();

    @JsonProperty("priority")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<TicketPriority> priority = JsonField.missing();

    @JsonProperty("resource_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceId = JsonField.missing();

    @JsonProperty("resource_kind")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> resourceKind = JsonField.missing();

    @JsonProperty("route")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> route = JsonField.missing();

    @JsonProperty("subject")
    private String subject;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateSupportTicketRequest() {}

    private CreateSupportTicketRequest(Builder builder) {
        this.bodyMarkdown = builder.bodyMarkdown;
        this.category = builder.category;
        this.harborId = builder.harborId;
        this.hyperfluidVersion = builder.hyperfluidVersion;
        this.locale = builder.locale;
        this.priority = builder.priority;
        this.resourceId = builder.resourceId;
        this.resourceKind = builder.resourceKind;
        this.route = builder.route;
        this.subject = builder.subject;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateSupportTicketRequest}.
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
        builder.bodyMarkdown = bodyMarkdown;
        builder.category = category;
        builder.harborId = harborId;
        builder.hyperfluidVersion = hyperfluidVersion;
        builder.locale = locale;
        builder.priority = priority;
        builder.resourceId = resourceId;
        builder.resourceKind = resourceKind;
        builder.route = route;
        builder.subject = subject;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The {@code body_markdown} property.
     *
     * @return the value, never null
     */
    public String bodyMarkdown() {
        return Utils.required(bodyMarkdown, "body_markdown");
    }

    /**
     * The {@code category} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TicketCategory> category() {
        return category.asOptional();
    }

    /**
     * Context carried from the page the reporter was on. Everything here is shown to them on the
     * form before the ticket is sent — the console collects nothing the customer has not seen.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> harborId() {
        return harborId.asOptional();
    }

    /**
     * The {@code hyperfluid_version} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> hyperfluidVersion() {
        return hyperfluidVersion.asOptional();
    }

    /**
     * Locale of the reporter's browser, as a language tag (<code>fr-FR</code>).
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> locale() {
        return locale.asOptional();
    }

    /**
     * The {@code priority} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<TicketPriority> priority() {
        return priority.asOptional();
    }

    /**
     * The {@code resource_id} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceId() {
        return resourceId.asOptional();
    }

    /**
     * The {@code resource_kind} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> resourceKind() {
        return resourceKind.asOptional();
    }

    /**
     * Path of the console page the reporter came from.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> route() {
        return route.asOptional();
    }

    /**
     * The {@code subject} property.
     *
     * @return the value, never null
     */
    public String subject() {
        return Utils.required(subject, "subject");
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
        CreateSupportTicketRequest that = (CreateSupportTicketRequest) o;
        return Objects.equals(bodyMarkdown, that.bodyMarkdown)
                && Objects.equals(category, that.category)
                && Objects.equals(harborId, that.harborId)
                && Objects.equals(hyperfluidVersion, that.hyperfluidVersion)
                && Objects.equals(locale, that.locale)
                && Objects.equals(priority, that.priority)
                && Objects.equals(resourceId, that.resourceId)
                && Objects.equals(resourceKind, that.resourceKind)
                && Objects.equals(route, that.route)
                && Objects.equals(subject, that.subject)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                bodyMarkdown,
                category,
                harborId,
                hyperfluidVersion,
                locale,
                priority,
                resourceId,
                resourceKind,
                route,
                subject,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateSupportTicketRequest{"
                + "bodyMarkdown="
                + bodyMarkdown
                + ", category="
                + category
                + ", harborId="
                + harborId
                + ", hyperfluidVersion="
                + hyperfluidVersion
                + ", locale="
                + locale
                + ", priority="
                + priority
                + ", resourceId="
                + resourceId
                + ", resourceKind="
                + resourceKind
                + ", route="
                + route
                + ", subject="
                + subject
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateSupportTicketRequest}. */
    public static final class Builder {
        private String bodyMarkdown;
        private JsonField<TicketCategory> category = JsonField.missing();
        private JsonField<UUID> harborId = JsonField.missing();
        private JsonField<String> hyperfluidVersion = JsonField.missing();
        private JsonField<String> locale = JsonField.missing();
        private JsonField<TicketPriority> priority = JsonField.missing();
        private JsonField<String> resourceId = JsonField.missing();
        private JsonField<String> resourceKind = JsonField.missing();
        private JsonField<String> route = JsonField.missing();
        private String subject;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The {@code body_markdown} property.
         *
         * @param bodyMarkdown the value
         * @return this builder
         */
        public Builder bodyMarkdown(String bodyMarkdown) {
            this.bodyMarkdown = bodyMarkdown;
            return this;
        }

        /**
         * The {@code category} property.
         *
         * @param category the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder category(TicketCategory category) {
            this.category = JsonField.ofNullable(category);
            return this;
        }

        /**
         * Context carried from the page the reporter was on. Everything here is shown to them on
         * the form before the ticket is sent — the console collects nothing the customer has not
         * seen.
         *
         * @param harborId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder harborId(UUID harborId) {
            this.harborId = JsonField.ofNullable(harborId);
            return this;
        }

        /**
         * The {@code hyperfluid_version} property.
         *
         * @param hyperfluidVersion the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder hyperfluidVersion(String hyperfluidVersion) {
            this.hyperfluidVersion = JsonField.ofNullable(hyperfluidVersion);
            return this;
        }

        /**
         * Locale of the reporter's browser, as a language tag (<code>fr-FR</code>).
         *
         * @param locale the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder locale(String locale) {
            this.locale = JsonField.ofNullable(locale);
            return this;
        }

        /**
         * The {@code priority} property.
         *
         * @param priority the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder priority(TicketPriority priority) {
            this.priority = JsonField.ofNullable(priority);
            return this;
        }

        /**
         * The {@code resource_id} property.
         *
         * @param resourceId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceId(String resourceId) {
            this.resourceId = JsonField.ofNullable(resourceId);
            return this;
        }

        /**
         * The {@code resource_kind} property.
         *
         * @param resourceKind the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder resourceKind(String resourceKind) {
            this.resourceKind = JsonField.ofNullable(resourceKind);
            return this;
        }

        /**
         * Path of the console page the reporter came from.
         *
         * @param route the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder route(String route) {
            this.route = JsonField.ofNullable(route);
            return this;
        }

        /**
         * The {@code subject} property.
         *
         * @param subject the value
         * @return this builder
         */
        public Builder subject(String subject) {
            this.subject = subject;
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
         * The {@code CreateSupportTicketRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateSupportTicketRequest build() {
            Utils.checkRequired(bodyMarkdown, "body_markdown");
            Utils.checkRequired(subject, "subject");
            return new CreateSupportTicketRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateSupportTicketRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateSupportTicketRequest fromJson(String json) {
        return Utils.parse(json, CreateSupportTicketRequest.class);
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
