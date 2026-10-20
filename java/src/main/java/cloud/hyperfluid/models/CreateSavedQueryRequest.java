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
import java.util.UUID;

/** Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}. */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class CreateSavedQueryRequest {
    @JsonProperty("alert_on_failure")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<Boolean> alertOnFailure = JsonField.missing();

    @JsonProperty("data_dock_id")
    private UUID dataDockId;

    @JsonProperty("description")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> description = JsonField.missing();

    @JsonProperty("schedule")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> schedule = JsonField.missing();

    @JsonProperty("service_account_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> serviceAccountId = JsonField.missing();

    @JsonProperty("sql_text")
    private String sqlText;

    @JsonProperty("tags")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> tags = JsonField.missing();

    @JsonProperty("title")
    private String title;

    @JsonProperty("visibility")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> visibility = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private CreateSavedQueryRequest() {}

    private CreateSavedQueryRequest(Builder builder) {
        this.alertOnFailure = builder.alertOnFailure;
        this.dataDockId = builder.dataDockId;
        this.description = builder.description;
        this.schedule = builder.schedule;
        this.serviceAccountId = builder.serviceAccountId;
        this.sqlText = builder.sqlText;
        this.tags = builder.tags.map(Utils::copyList);
        this.title = builder.title;
        this.visibility = builder.visibility;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code CreateSavedQueryRequest}.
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
        builder.alertOnFailure = alertOnFailure;
        builder.dataDockId = dataDockId;
        builder.description = description;
        builder.schedule = schedule;
        builder.serviceAccountId = serviceAccountId;
        builder.sqlText = sqlText;
        builder.tags = tags.map(Utils::mutableList);
        builder.title = title;
        builder.visibility = visibility;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Whether the schedule gets its default "keeps failing" alert rule. Omitted means yes.
     *
     * @return the value, empty when unset or null
     */
    public Optional<Boolean> alertOnFailure() {
        return alertOnFailure.asOptional();
    }

    /**
     * The {@code data_dock_id} property.
     *
     * @return the value, never null
     */
    public UUID dataDockId() {
        return Utils.required(dataDockId, "data_dock_id");
    }

    /**
     * The {@code description} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> description() {
        return description.asOptional();
    }

    /**
     * Cron expression. Omitted or <code>null</code> means the query only runs on demand.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> schedule() {
        return schedule.asOptional();
    }

    /**
     * The service account the schedule runs as. Required whenever <code>schedule</code> is set,
     * ignored otherwise — an on-demand query runs on its caller's own token and needs no standing
     * identity.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> serviceAccountId() {
        return serviceAccountId.asOptional();
    }

    /**
     * The {@code sql_text} property.
     *
     * @return the value, never null
     */
    public String sqlText() {
        return Utils.required(sqlText, "sql_text");
    }

    /**
     * The {@code tags} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> tags() {
        return tags.asOptional();
    }

    /**
     * The {@code title} property.
     *
     * @return the value, never null
     */
    public String title() {
        return Utils.required(title, "title");
    }

    /**
     * The {@code visibility} property.
     *
     * @return the value, empty when unset or null
     */
    public Optional<String> visibility() {
        return visibility.asOptional();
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
        CreateSavedQueryRequest that = (CreateSavedQueryRequest) o;
        return Objects.equals(alertOnFailure, that.alertOnFailure)
                && Objects.equals(dataDockId, that.dataDockId)
                && Objects.equals(description, that.description)
                && Objects.equals(schedule, that.schedule)
                && Objects.equals(serviceAccountId, that.serviceAccountId)
                && Objects.equals(sqlText, that.sqlText)
                && Objects.equals(tags, that.tags)
                && Objects.equals(title, that.title)
                && Objects.equals(visibility, that.visibility)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                alertOnFailure,
                dataDockId,
                description,
                schedule,
                serviceAccountId,
                sqlText,
                tags,
                title,
                visibility,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "CreateSavedQueryRequest{"
                + "alertOnFailure="
                + alertOnFailure
                + ", dataDockId="
                + dataDockId
                + ", description="
                + description
                + ", schedule="
                + schedule
                + ", serviceAccountId="
                + serviceAccountId
                + ", sqlText="
                + sqlText
                + ", tags="
                + tags
                + ", title="
                + title
                + ", visibility="
                + visibility
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link CreateSavedQueryRequest}. */
    public static final class Builder {
        private JsonField<Boolean> alertOnFailure = JsonField.missing();
        private UUID dataDockId;
        private JsonField<String> description = JsonField.missing();
        private JsonField<String> schedule = JsonField.missing();
        private JsonField<UUID> serviceAccountId = JsonField.missing();
        private String sqlText;
        private JsonField<List<String>> tags = JsonField.missing();
        private String title;
        private JsonField<String> visibility = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Whether the schedule gets its default "keeps failing" alert rule. Omitted means yes.
         *
         * @param alertOnFailure the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder alertOnFailure(Boolean alertOnFailure) {
            this.alertOnFailure = JsonField.ofNullable(alertOnFailure);
            return this;
        }

        /**
         * The {@code data_dock_id} property.
         *
         * @param dataDockId the value
         * @return this builder
         */
        public Builder dataDockId(UUID dataDockId) {
            this.dataDockId = dataDockId;
            return this;
        }

        /**
         * The {@code description} property.
         *
         * @param description the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder description(String description) {
            this.description = JsonField.ofNullable(description);
            return this;
        }

        /**
         * Cron expression. Omitted or <code>null</code> means the query only runs on demand.
         *
         * @param schedule the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder schedule(String schedule) {
            this.schedule = JsonField.ofNullable(schedule);
            return this;
        }

        /**
         * The service account the schedule runs as. Required whenever <code>schedule</code> is set,
         * ignored otherwise — an on-demand query runs on its caller's own token and needs no
         * standing identity.
         *
         * @param serviceAccountId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder serviceAccountId(UUID serviceAccountId) {
            this.serviceAccountId = JsonField.ofNullable(serviceAccountId);
            return this;
        }

        /**
         * The {@code sql_text} property.
         *
         * @param sqlText the value
         * @return this builder
         */
        public Builder sqlText(String sqlText) {
            this.sqlText = sqlText;
            return this;
        }

        /**
         * The {@code tags} property.
         *
         * @param tags the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder tags(List<String> tags) {
            this.tags = JsonField.ofNullable(Utils.mutableList(tags));
            return this;
        }

        /**
         * Adds an item to {@code tags}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addTagsItem(String item) {
            List<String> items = this.tags.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.tags = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * The {@code title} property.
         *
         * @param title the value
         * @return this builder
         */
        public Builder title(String title) {
            this.title = title;
            return this;
        }

        /**
         * The {@code visibility} property.
         *
         * @param visibility the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder visibility(String visibility) {
            this.visibility = JsonField.ofNullable(visibility);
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
         * The {@code CreateSavedQueryRequest}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public CreateSavedQueryRequest build() {
            Utils.checkRequired(dataDockId, "data_dock_id");
            Utils.checkRequired(sqlText, "sql_text");
            Utils.checkRequired(title, "title");
            return new CreateSavedQueryRequest(this);
        }
    }

    /**
     * Parse {@code json} as {@code CreateSavedQueryRequest}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static CreateSavedQueryRequest fromJson(String json) {
        return Utils.parse(json, CreateSavedQueryRequest.class);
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
