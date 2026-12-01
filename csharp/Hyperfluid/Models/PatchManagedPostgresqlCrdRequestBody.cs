// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PatchManagedPostgresqlCrdRequestBody</c> object.</summary>
public sealed partial record PatchManagedPostgresqlCrdRequestBody
{
    /// <summary>The <c>backup_placement</c> property.</summary>
    [JsonPropertyName("backup_placement")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<BackupPlacement?>))]
    public MaybeUnset<BackupPlacement?> BackupPlacement { get; init; }

    /// <summary>The <c>backup_policy</c> property.</summary>
    [JsonPropertyName("backup_policy")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<BackupPolicy?>))]
    public MaybeUnset<BackupPolicy?> BackupPolicy { get; init; }

    /// <summary>
    /// Attach a backup target (by id) to a database that has none yet, which
    /// enables its backups. Refused with 409 once it archives somewhere: moving
    /// it would strand its backups on the old target. Re-sending the current
    /// target is a no-op. <c>None</c> leaves the current target unchanged.
    /// </summary>
    [JsonPropertyName("backup_target_id")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<Guid?>))]
    public MaybeUnset<Guid?> BackupTargetId { get; init; }

    /// <summary>The <c>configuration</c> property.</summary>
    [JsonPropertyName("configuration")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<Configuration?>))]
    public MaybeUnset<Configuration?> Configuration { get; init; }

    /// <summary>
    /// Optional description (DB-only, not stored in CRD)
    /// </summary>
    [JsonPropertyName("description")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<string?>))]
    public MaybeUnset<string?> Description { get; init; }

    /// <summary>
    /// When false, no external NodePort Service is created and no public endpoint
    /// is published. Flippable after creation.
    /// </summary>
    [JsonPropertyName("expose_to_internet")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> ExposeToInternet { get; init; }

    /// <summary>The <c>node_tier</c> property.</summary>
    [JsonPropertyName("node_tier")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<NodeTier?>))]
    public MaybeUnset<NodeTier?> NodeTier { get; init; }

    /// <summary>The <c>pitr</c> property.</summary>
    [JsonPropertyName("pitr")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<PitrRequest?>))]
    public MaybeUnset<PitrRequest?> Pitr { get; init; }

    /// <summary>The <c>placement</c> property.</summary>
    [JsonPropertyName("placement")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<PlacementEditDto?>))]
    public MaybeUnset<PlacementEditDto?> Placement { get; init; }

    /// <summary>
    /// ADR-0062: <c>true</c> lets principals holding
    /// <c>managed_postgresql:port_forward</c> on this database open
    /// <c>hfctl port-forward</c> tunnels to its PostgreSQL port; <c>false</c> turns it
    /// off (written to the resource as <c>false</c>). <c>None</c> leaves it unchanged.
    /// <c>true</c> is refused with 403 <c>PORT_FORWARD_DISABLED</c> while the platform
    /// administrator keeps the <c>managed_postgresql_port_forward</c> security rule
    /// off; <c>false</c> is always accepted.
    /// </summary>
    [JsonPropertyName("port_forward")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<bool?>))]
    public MaybeUnset<bool?> PortForward { get; init; }

    /// <summary>
    /// Storage capacity in GB (1-30)
    /// </summary>
    [JsonPropertyName("storage_capacity")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<int?>))]
    public MaybeUnset<int?> StorageCapacity { get; init; }

    /// <summary>
    /// User-defined tags (DB-only, not stored in CRD)
    /// </summary>
    [JsonPropertyName("tags")]
    [JsonIgnore(Condition = JsonIgnoreCondition.WhenWritingDefault)]
    [JsonConverter(typeof(MaybeUnsetConverter<IReadOnlyList<string>?>))]
    public MaybeUnset<IReadOnlyList<string>?> Tags { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PatchManagedPostgresqlCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BackupPlacement, other.BackupPlacement)
        && global::Hyperfluid.Equality.Equal(BackupPolicy, other.BackupPolicy)
        && global::Hyperfluid.Equality.Equal(BackupTargetId, other.BackupTargetId)
        && global::Hyperfluid.Equality.Equal(Configuration, other.Configuration)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(ExposeToInternet, other.ExposeToInternet)
        && global::Hyperfluid.Equality.Equal(NodeTier, other.NodeTier)
        && global::Hyperfluid.Equality.Equal(Pitr, other.Pitr)
        && global::Hyperfluid.Equality.Equal(Placement, other.Placement)
        && global::Hyperfluid.Equality.Equal(PortForward, other.PortForward)
        && global::Hyperfluid.Equality.Equal(StorageCapacity, other.StorageCapacity)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BackupPlacement));
        hash.Add(global::Hyperfluid.Equality.Hash(BackupPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(BackupTargetId));
        hash.Add(global::Hyperfluid.Equality.Hash(Configuration));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(ExposeToInternet));
        hash.Add(global::Hyperfluid.Equality.Hash(NodeTier));
        hash.Add(global::Hyperfluid.Equality.Hash(Pitr));
        hash.Add(global::Hyperfluid.Equality.Hash(Placement));
        hash.Add(global::Hyperfluid.Equality.Hash(PortForward));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageCapacity));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
