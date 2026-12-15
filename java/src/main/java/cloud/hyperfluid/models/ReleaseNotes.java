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

/**
 * The notes of a release (ADR-0060 D13.5), drafted from the Spec deltas of the Changes it carries,
 * never from commit messages; editable, outside <code>content_hash</code>.
 *
 * <p>Immutable: build one with {@link #builder()}, change a copy with {@link #toBuilder()}.
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@JsonIgnoreProperties(ignoreUnknown = true)
@JsonAutoDetect(
        getterVisibility = Visibility.NONE,
        isGetterVisibility = Visibility.NONE,
        setterVisibility = Visibility.NONE)
public final class ReleaseNotes {
    @JsonProperty("changed")
    private List<Line> changed;

    @JsonProperty("database")
    private String database;

    @JsonProperty("described")
    private List<Line> described;

    @JsonProperty("fixed")
    private List<Line> fixed;

    @JsonProperty("for_users")
    private List<Line> forUsers;

    @JsonProperty("migrations")
    @JsonInclude(JsonInclude.Include.NON_EMPTY)
    private JsonField<List<String>> migrations = JsonField.missing();

    @JsonProperty("new")
    private List<Line> new_;

    @JsonProperty("requirements")
    private RequirementsTally requirements;

    @JsonProperty("withdrawn")
    private List<Line> withdrawn;

    private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

    private ReleaseNotes() {}

    private ReleaseNotes(Builder builder) {
        this.changed = Utils.copyList(builder.changed);
        this.database = builder.database;
        this.described = Utils.copyList(builder.described);
        this.fixed = Utils.copyList(builder.fixed);
        this.forUsers = Utils.copyList(builder.forUsers);
        this.migrations = builder.migrations.map(Utils::copyList);
        this.new_ = Utils.copyList(builder.new_);
        this.requirements = builder.requirements;
        this.withdrawn = Utils.copyList(builder.withdrawn);
        this.additionalProperties.putAll(builder.additionalProperties);
    }

    /**
     * A builder of {@code ReleaseNotes}.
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
        builder.changed = Utils.mutableList(changed);
        builder.database = database;
        builder.described = Utils.mutableList(described);
        builder.fixed = Utils.mutableList(fixed);
        builder.forUsers = Utils.mutableList(forUsers);
        builder.migrations = migrations.map(Utils::mutableList);
        builder.new_ = Utils.mutableList(new_);
        builder.requirements = requirements;
        builder.withdrawn = Utils.mutableList(withdrawn);
        builder.additionalProperties.putAll(additionalProperties);
        return builder;
    }

    /**
     * Items modified.
     *
     * @return the value, never null
     */
    public List<Line> changed() {
        return Utils.required(changed, "changed");
    }

    /**
     * What the release does to the data, from the migration ledger, in words (editable).
     *
     * @return the value, never null
     */
    public String database() {
        return Utils.required(database, "database");
    }

    /**
     * What <code>describe</code> Changes wrote into the Spec of what was already built: never New,
     * since users already had it (UX revision 9.8). Absent in notes kept before it existed.
     *
     * @return the value, empty when unset
     */
    public Optional<List<Line>> described() {
        return Optional.ofNullable(described);
    }

    /**
     * The Examples <code>fix</code> Changes made pass.
     *
     * @return the value, never null
     */
    public List<Line> fixed() {
        return Utils.required(fixed, "fixed");
    }

    /**
     * What each Change's author wants users to know.
     *
     * @return the value, never null
     */
    public List<Line> forUsers() {
        return Utils.required(forUsers, "for_users");
    }

    /**
     * The migrations the release runs, by file name: empty for none. Absent in notes recorded
     * before it was kept, which read "not recorded", never "no migration".
     *
     * @return the value, empty when unset or null
     */
    public Optional<List<String>> migrations() {
        return migrations.asOptional();
    }

    /**
     * Needs and Screens added by <code>feature</code> Changes.
     *
     * @return the value, never null
     */
    public List<Line> new_() {
        return Utils.required(new_, "new");
    }

    /**
     * The {@code requirements} property.
     *
     * @return the value, never null
     */
    public RequirementsTally requirements() {
        return Utils.required(requirements, "requirements");
    }

    /**
     * <code>revert</code> Changes.
     *
     * @return the value, never null
     */
    public List<Line> withdrawn() {
        return Utils.required(withdrawn, "withdrawn");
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
        ReleaseNotes that = (ReleaseNotes) o;
        return Objects.equals(changed, that.changed)
                && Objects.equals(database, that.database)
                && Objects.equals(described, that.described)
                && Objects.equals(fixed, that.fixed)
                && Objects.equals(forUsers, that.forUsers)
                && Objects.equals(migrations, that.migrations)
                && Objects.equals(new_, that.new_)
                && Objects.equals(requirements, that.requirements)
                && Objects.equals(withdrawn, that.withdrawn)
                && Objects.equals(additionalProperties, that.additionalProperties);
    }

    @Override
    public int hashCode() {
        return Objects.hash(
                changed,
                database,
                described,
                fixed,
                forUsers,
                migrations,
                new_,
                requirements,
                withdrawn,
                additionalProperties);
    }

    @Override
    public String toString() {
        return "ReleaseNotes{"
                + "changed="
                + changed
                + ", database="
                + database
                + ", described="
                + described
                + ", fixed="
                + fixed
                + ", forUsers="
                + forUsers
                + ", migrations="
                + migrations
                + ", new_="
                + new_
                + ", requirements="
                + requirements
                + ", withdrawn="
                + withdrawn
                + ", additionalProperties="
                + additionalProperties
                + "}";
    }

    /** Builds {@link ReleaseNotes}. */
    public static final class Builder {
        private List<Line> changed;
        private String database;
        private List<Line> described;
        private List<Line> fixed;
        private List<Line> forUsers;
        private JsonField<List<String>> migrations = JsonField.missing();
        private List<Line> new_;
        private RequirementsTally requirements;
        private List<Line> withdrawn;
        private final Map<String, JsonNode> additionalProperties = new LinkedHashMap<>();

        private Builder() {}

        /**
         * Items modified.
         *
         * @param changed the value
         * @return this builder
         */
        public Builder changed(List<Line> changed) {
            this.changed = Utils.mutableList(changed);
            return this;
        }

        /**
         * Adds an item to {@code changed}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addChangedItem(Line item) {
            if (this.changed == null) {
                this.changed = new ArrayList<>();
            }
            this.changed.add(item);
            return this;
        }

        /**
         * What the release does to the data, from the migration ledger, in words (editable).
         *
         * @param database the value
         * @return this builder
         */
        public Builder database(String database) {
            this.database = database;
            return this;
        }

        /**
         * What <code>describe</code> Changes wrote into the Spec of what was already built: never
         * New, since users already had it (UX revision 9.8). Absent in notes kept before it
         * existed.
         *
         * @param described the value
         * @return this builder
         */
        public Builder described(List<Line> described) {
            this.described = Utils.mutableList(described);
            return this;
        }

        /**
         * Adds an item to {@code described}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addDescribedItem(Line item) {
            if (this.described == null) {
                this.described = new ArrayList<>();
            }
            this.described.add(item);
            return this;
        }

        /**
         * The Examples <code>fix</code> Changes made pass.
         *
         * @param fixed the value
         * @return this builder
         */
        public Builder fixed(List<Line> fixed) {
            this.fixed = Utils.mutableList(fixed);
            return this;
        }

        /**
         * Adds an item to {@code fixed}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addFixedItem(Line item) {
            if (this.fixed == null) {
                this.fixed = new ArrayList<>();
            }
            this.fixed.add(item);
            return this;
        }

        /**
         * What each Change's author wants users to know.
         *
         * @param forUsers the value
         * @return this builder
         */
        public Builder forUsers(List<Line> forUsers) {
            this.forUsers = Utils.mutableList(forUsers);
            return this;
        }

        /**
         * Adds an item to {@code for_users}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addForUsersItem(Line item) {
            if (this.forUsers == null) {
                this.forUsers = new ArrayList<>();
            }
            this.forUsers.add(item);
            return this;
        }

        /**
         * The migrations the release runs, by file name: empty for none. Absent in notes recorded
         * before it was kept, which read "not recorded", never "no migration".
         *
         * @param migrations the value, null to send an explicit {@code null}
         * @return this builder
         */
        public Builder migrations(List<String> migrations) {
            this.migrations = JsonField.ofNullable(Utils.mutableList(migrations));
            return this;
        }

        /**
         * Adds an item to {@code migrations}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addMigrationsItem(String item) {
            List<String> items = this.migrations.orNull();
            if (items == null) {
                items = new ArrayList<>();
                this.migrations = JsonField.ofNullable(items);
            }
            items.add(item);
            return this;
        }

        /**
         * Needs and Screens added by <code>feature</code> Changes.
         *
         * @param new_ the value
         * @return this builder
         */
        public Builder new_(List<Line> new_) {
            this.new_ = Utils.mutableList(new_);
            return this;
        }

        /**
         * Adds an item to {@code new}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addNewItem(Line item) {
            if (this.new_ == null) {
                this.new_ = new ArrayList<>();
            }
            this.new_.add(item);
            return this;
        }

        /**
         * The {@code requirements} property.
         *
         * @param requirements the value
         * @return this builder
         */
        public Builder requirements(RequirementsTally requirements) {
            this.requirements = requirements;
            return this;
        }

        /**
         * <code>revert</code> Changes.
         *
         * @param withdrawn the value
         * @return this builder
         */
        public Builder withdrawn(List<Line> withdrawn) {
            this.withdrawn = Utils.mutableList(withdrawn);
            return this;
        }

        /**
         * Adds an item to {@code withdrawn}.
         *
         * @param item the item
         * @return this builder
         */
        public Builder addWithdrawnItem(Line item) {
            if (this.withdrawn == null) {
                this.withdrawn = new ArrayList<>();
            }
            this.withdrawn.add(item);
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
         * The {@code ReleaseNotes}.
         *
         * @return the immutable value
         * @throws IllegalStateException when a required property is not set
         */
        public ReleaseNotes build() {
            Utils.checkRequired(changed, "changed");
            Utils.checkRequired(database, "database");
            Utils.checkRequired(fixed, "fixed");
            Utils.checkRequired(forUsers, "for_users");
            Utils.checkRequired(new_, "new");
            Utils.checkRequired(requirements, "requirements");
            Utils.checkRequired(withdrawn, "withdrawn");
            return new ReleaseNotes(this);
        }
    }

    /**
     * Parse {@code json} as {@code ReleaseNotes}.
     *
     * @param json the JSON text
     * @return the value
     * @throws cloud.hyperfluid.exceptions.InvalidDataException if it is not valid JSON of this
     *     shape
     */
    public static ReleaseNotes fromJson(String json) {
        return Utils.parse(json, ReleaseNotes.class);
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
