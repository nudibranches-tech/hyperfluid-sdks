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

/**
 * A Preview as the Deployments tab and the Change header list it.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class PreviewEntry {
    @JsonProperty("app_slug")
    private String appSlug;

    @JsonProperty("apps")
    private List<PlaceAppView> apps;

    @JsonProperty("build_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> buildId = JsonField.missing();

    @JsonProperty("can_start")
    private Boolean canStart;

    @JsonProperty("can_stop")
    private Boolean canStop;

    @JsonProperty("change_id")
    private UUID changeId;

    @JsonProperty("change_status")
    private ChangeStatus changeStatus;

    @JsonProperty("container_app_id")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<UUID> containerAppId = JsonField.missing();

    @JsonProperty("number")
    private Integer number;

    @JsonProperty("resources")
    private List<PlaceResourceView> resources;

    @JsonProperty("state")
    private PreviewPowerView state;

    @JsonProperty("title")
    private String title;

    @JsonProperty("url")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<String> url = JsonField.missing();

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private PreviewEntry() {}

    private PreviewEntry(Builder builder) {
        this.appSlug = builder.appSlug;
        this.apps = Utils.copyList(builder.apps);
        this.buildId = builder.buildId;
        this.canStart = builder.canStart;
        this.canStop = builder.canStop;
        this.changeId = builder.changeId;
        this.changeStatus = builder.changeStatus;
        this.containerAppId = builder.containerAppId;
        this.number = builder.number;
        this.resources = Utils.copyList(builder.resources);
        this.state = builder.state;
        this.title = builder.title;
        this.url = builder.url;
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code PreviewEntry}.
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
        builder.appSlug = appSlug;
        builder.apps = Utils.mutableList(apps);
        builder.buildId = buildId;
        builder.canStart = canStart;
        builder.canStop = canStop;
        builder.changeId = changeId;
        builder.changeStatus = changeStatus;
        builder.containerAppId = containerAppId;
        builder.number = number;
        builder.resources = Utils.mutableList(resources);
        builder.state = state;
        builder.title = title;
        builder.url = url;
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * The app's name: <code>&lt;slug&gt;-c&lt;n&gt;</code>.
     *
     * @return the value, never null
     */
    public String appSlug() {
        return Utils.required(appSlug, "app_slug");
    }

    /**
     * Every app it runs, one per part; empty for a Preview of before parts, whose one app is <code>
     * container_app_id</code>.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PlaceAppView>> apps() {
        return Optional.ofNullable(apps);
    }

    /**
     * The Build the Preview runs.
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> buildId() {
        return buildId.asOptional();
    }

    /**
     * The caller may press Start now.
     *
     * @return the value, never null
     */
    public Boolean canStart() {
        return Utils.required(canStart, "can_start");
    }

    /**
     * The caller may press Stop now.
     *
     * @return the value, never null
     */
    public Boolean canStop() {
        return Utils.required(canStop, "can_stop");
    }

    /**
     * The {@code change_id} property.
     *
     * @return the value, never null
     */
    public UUID changeId() {
        return Utils.required(changeId, "change_id");
    }

    /**
     * The {@code change_status} property.
     *
     * @return the value, never null
     */
    public ChangeStatus changeStatus() {
        return Utils.required(changeStatus, "change_status");
    }

    /**
     * The container app that serves it (its page in Container apps).
     *
     * @return the value, empty when unset or null
     */
    public Optional<UUID> containerAppId() {
        return containerAppId.asOptional();
    }

    /**
     * The {@code number} property.
     *
     * @return the value, never null
     */
    public Integer number() {
        return Utils.required(number, "number");
    }

    /**
     * Its own infrastructure (Postgres, buckets), from the ledger; empty for a Preview without any.
     *
     * @return the value, empty when unset
     */
    public Optional<List<PlaceResourceView>> resources() {
        return Optional.ofNullable(resources);
    }

    /**
     * The {@code state} property.
     *
     * @return the value, never null
     */
    public PreviewPowerView state() {
        return Utils.required(state, "state");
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
     * The {@code url} property.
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
        PreviewEntry that = (PreviewEntry) o;
        return Objects.equals(appSlug, that.appSlug)
                && Objects.equals(apps, that.apps)
                && Objects.equals(buildId, that.buildId)
                && Objects.equals(canStart, that.canStart)
                && Objects.equals(canStop, that.canStop)
                && Objects.equals(changeId, that.changeId)
                && Objects.equals(changeStatus, that.changeStatus)
                && Objects.equals(containerAppId, that.containerAppId)
                && Objects.equals(number, that.number)
                && Objects.equals(resources, that.resources)
                && Objects.equals(state, that.state)
                && Objects.equals(title, that.title)
                && Objects.equals(url, that.url)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                appSlug,
                apps,
                buildId,
                canStart,
                canStop,
                changeId,
                changeStatus,
                containerAppId,
                number,
                resources,
                state,
                title,
                url,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "PreviewEntry{"
                + "appSlug="
                + appSlug
                + ", apps="
                + apps
                + ", buildId="
                + buildId
                + ", canStart="
                + canStart
                + ", canStop="
                + canStop
                + ", changeId="
                + changeId
                + ", changeStatus="
                + changeStatus
                + ", containerAppId="
                + containerAppId
                + ", number="
                + number
                + ", resources="
                + resources
                + ", state="
                + state
                + ", title="
                + title
                + ", url="
                + url
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link PreviewEntry}. */
    public static final class Builder {
        private String appSlug;
        private List<PlaceAppView> apps;
        private JsonField<UUID> buildId = JsonField.missing();
        private Boolean canStart;
        private Boolean canStop;
        private UUID changeId;
        private ChangeStatus changeStatus;
        private JsonField<UUID> containerAppId = JsonField.missing();
        private Integer number;
        private List<PlaceResourceView> resources;
        private PreviewPowerView state;
        private String title;
        private JsonField<String> url = JsonField.missing();
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * The app's name: <code>&lt;slug&gt;-c&lt;n&gt;</code>.
         *
         * @param appSlug the value
         * @return this builder
         */
        public Builder appSlug(String appSlug) {
            this.appSlug = appSlug;
            return this;
        }

        /**
         * Every app it runs, one per part; empty for a Preview of before parts, whose one app is
         * <code>container_app_id</code>.
         *
         * @param apps the value
         * @return this builder
         */
        public Builder apps(List<PlaceAppView> apps) {
            this.apps = Utils.mutableList(apps);
            return this;
        }

        /**
         * Adds an item to {@code apps}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addAppsItem(PlaceAppView item) {
            if (this.apps == null) {
                this.apps = new ArrayList<>();
            }
            this.apps.add(item);
            return this;
        }

        /**
         * The Build the Preview runs.
         *
         * @param buildId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder buildId(UUID buildId) {
            this.buildId = JsonField.ofNullable(buildId);
            return this;
        }

        /**
         * The caller may press Start now.
         *
         * @param canStart the value
         * @return this builder
         */
        public Builder canStart(Boolean canStart) {
            this.canStart = canStart;
            return this;
        }

        /**
         * The caller may press Stop now.
         *
         * @param canStop the value
         * @return this builder
         */
        public Builder canStop(Boolean canStop) {
            this.canStop = canStop;
            return this;
        }

        /**
         * The {@code change_id} property.
         *
         * @param changeId the value
         * @return this builder
         */
        public Builder changeId(UUID changeId) {
            this.changeId = changeId;
            return this;
        }

        /**
         * The {@code change_status} property.
         *
         * @param changeStatus the value
         * @return this builder
         */
        public Builder changeStatus(ChangeStatus changeStatus) {
            this.changeStatus = changeStatus;
            return this;
        }

        /**
         * The container app that serves it (its page in Container apps).
         *
         * @param containerAppId the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder containerAppId(UUID containerAppId) {
            this.containerAppId = JsonField.ofNullable(containerAppId);
            return this;
        }

        /**
         * The {@code number} property.
         *
         * @param number the value
         * @return this builder
         */
        public Builder number(Integer number) {
            this.number = number;
            return this;
        }

        /**
         * Its own infrastructure (Postgres, buckets), from the ledger; empty for a Preview without
         * any.
         *
         * @param resources the value
         * @return this builder
         */
        public Builder resources(List<PlaceResourceView> resources) {
            this.resources = Utils.mutableList(resources);
            return this;
        }

        /**
         * Adds an item to {@code resources}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addResourcesItem(PlaceResourceView item) {
            if (this.resources == null) {
                this.resources = new ArrayList<>();
            }
            this.resources.add(item);
            return this;
        }

        /**
         * The {@code state} property.
         *
         * @param state the value
         * @return this builder
         */
        public Builder state(PreviewPowerView state) {
            this.state = state;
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
         * The {@code url} property.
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
         * The {@code PreviewEntry}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public PreviewEntry build() {
            Utils.checkRequired(appSlug, "app_slug");
            Utils.checkRequired(canStart, "can_start");
            Utils.checkRequired(canStop, "can_stop");
            Utils.checkRequired(changeId, "change_id");
            Utils.checkRequired(changeStatus, "change_status");
            Utils.checkRequired(number, "number");
            Utils.checkRequired(state, "state");
            Utils.checkRequired(title, "title");
            return new PreviewEntry(this);
        }
    }

    /**
     * Parse {@code json} as {@code PreviewEntry}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static PreviewEntry fromJson(String json) {
        return Utils.parse(json, PreviewEntry.class);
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
