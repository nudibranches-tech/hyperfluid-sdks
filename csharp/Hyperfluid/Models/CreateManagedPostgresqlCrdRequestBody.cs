// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateManagedPostgresqlCrdRequestBody</c> object.</summary>
public sealed partial record CreateManagedPostgresqlCrdRequestBody
{
    /// <summary>The <c>backup_placement</c> property.</summary>
    [JsonPropertyName("backup_placement")]
    public BackupPlacement? BackupPlacement { get; init; }

    /// <summary>The <c>backup_policy</c> property.</summary>
    [JsonPropertyName("backup_policy")]
    public BackupPolicy? BackupPolicy { get; init; }

    /// <summary>
    /// BackupTarget to use for on-demand and scheduled backups. Required when
    /// <c>backup_policy</c> is <c>automated</c>. Optional for <c>manual</c>, where it enables
    /// on-demand backups (target only, no schedule).
    /// </summary>
    [JsonPropertyName("backup_target_id")]
    public Guid? BackupTargetId { get; init; }

    /// <summary>The <c>configuration</c> property.</summary>
    [JsonPropertyName("configuration")]
    public Configuration? Configuration { get; init; }

    /// <summary>
    /// Name of the application database to create inside the PostgreSQL cluster.
    /// Must be a valid PostgreSQL identifier: lowercase letters, digits, and underscores only; must start with a letter or underscore.
    /// </summary>
    [JsonPropertyName("database_name")]
    public required string DatabaseName { get; init; }

    /// <summary>
    /// Optional description for this database instance
    /// </summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>egress</c> property.</summary>
    [JsonPropertyName("egress")]
    public WorkloadEgress? Egress { get; init; }

    /// <summary>The <c>engine</c> property.</summary>
    [JsonPropertyName("engine")]
    public Engine? Engine { get; init; }

    /// <summary>
    /// When true, the instance gets an external endpoint, published in its status.
    /// Defaults to false — clusters are private (in-cluster only)
    /// unless explicitly opted in.
    /// </summary>
    [JsonPropertyName("expose_to_internet")]
    public bool? ExposeToInternet { get; init; }

    /// <summary>
    /// Extensions to enable from the platform catalog, by name. Each must be
    /// offered for the database's <c>engine</c>, which follows them when absent
    /// (PostGIS extensions need the <c>postgis</c> engine). Absent or empty enables none.
    /// </summary>
    [JsonPropertyName("extensions")]
    public IReadOnlyList<string>? Extensions { get; init; }

    /// <summary>
    /// Must be a valid slug: lowercase letters, digits, and hyphens only; cannot start or end with a hyphen.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>node_tier</c> property.</summary>
    [JsonPropertyName("node_tier")]
    public NodeTier? NodeTier { get; init; }

    /// <summary>The <c>pitr</c> property.</summary>
    [JsonPropertyName("pitr")]
    public PitrRequest? Pitr { get; init; }

    /// <summary>
    /// The placement group to run in, <c>shared-pool</c> included: id
    /// from <c>GET .../placement-groups?product=ManagedPostgreSQL</c>. Absent takes
    /// the defaults, resolved by the platform when the database is created and
    /// never written into it. The instances and the connection pooler run
    /// there; import and backup jobs run where the scheduler puts them. A
    /// group that does not exist or that the organization may not use is
    /// refused with 422 <c>PLACEMENT_GROUP_NOT_USABLE</c>; a data volume that would
    /// land on storage not serving the group with 422 <c>STORAGE_NOT_SERVING</c>.
    /// </summary>
    [JsonPropertyName("placement_group")]
    public string? PlacementGroup { get; init; }

    /// <summary>
    /// Lets principals holding <c>managed_postgresql:port_forward</c> on
    /// this database open <c>hfctl port-forward</c> tunnels to its PostgreSQL port.
    /// Absent is off, and the field stays absent in the resource: it is never
    /// defaulted. <c>true</c> is refused with 403 <c>PORT_FORWARD_DISABLED</c> while the
    /// platform administrator keeps the <c>managed_postgresql_port_forward</c>
    /// security rule off.
    /// </summary>
    [JsonPropertyName("port_forward")]
    public bool? PortForward { get; init; }

    /// <summary>The <c>restore</c> property.</summary>
    [JsonPropertyName("restore")]
    public RestoreFromBackup? Restore { get; init; }

    /// <summary>
    /// Storage capacity in GB (1-30)
    /// </summary>
    [JsonPropertyName("storage_capacity")]
    public int? StorageCapacity { get; init; }

    /// <summary>
    /// User-defined tags
    /// </summary>
    [JsonPropertyName("tags")]
    public IReadOnlyList<string>? Tags { get; init; }

    /// <summary>
    /// PostgreSQL major version, 14 or newer (e.g. "17"); PostgreSQL 13 is end of life.
    /// </summary>
    [JsonPropertyName("version")]
    public string? Version { get; init; }

    /// <summary>
    /// Volume backend (a <c>VolumeBackend</c> id, from <c>GET
    /// /organizations/{id}/volume-backends?product=ManagedPostgreSQL</c>) to place the database volume
    /// on, WAL included. Absent, the platform applies the default of the environment, else of the
    /// organization, else its own. A restore does not take the source's backend. <c>403</c> when the
    /// backend is not granted to the environment, <c>422</c> when it is not ready.
    /// </summary>
    [JsonPropertyName("volume_backend")]
    public string? VolumeBackend { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateManagedPostgresqlCrdRequestBody? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BackupPlacement, other.BackupPlacement)
        && global::Hyperfluid.Equality.Equal(BackupPolicy, other.BackupPolicy)
        && global::Hyperfluid.Equality.Equal(BackupTargetId, other.BackupTargetId)
        && global::Hyperfluid.Equality.Equal(Configuration, other.Configuration)
        && global::Hyperfluid.Equality.Equal(DatabaseName, other.DatabaseName)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Egress, other.Egress)
        && global::Hyperfluid.Equality.Equal(Engine, other.Engine)
        && global::Hyperfluid.Equality.Equal(ExposeToInternet, other.ExposeToInternet)
        && global::Hyperfluid.Equality.Equal(Extensions, other.Extensions)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(NodeTier, other.NodeTier)
        && global::Hyperfluid.Equality.Equal(Pitr, other.Pitr)
        && global::Hyperfluid.Equality.Equal(PlacementGroup, other.PlacementGroup)
        && global::Hyperfluid.Equality.Equal(PortForward, other.PortForward)
        && global::Hyperfluid.Equality.Equal(Restore, other.Restore)
        && global::Hyperfluid.Equality.Equal(StorageCapacity, other.StorageCapacity)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(VolumeBackend, other.VolumeBackend)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BackupPlacement));
        hash.Add(global::Hyperfluid.Equality.Hash(BackupPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(BackupTargetId));
        hash.Add(global::Hyperfluid.Equality.Hash(Configuration));
        hash.Add(global::Hyperfluid.Equality.Hash(DatabaseName));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Egress));
        hash.Add(global::Hyperfluid.Equality.Hash(Engine));
        hash.Add(global::Hyperfluid.Equality.Hash(ExposeToInternet));
        hash.Add(global::Hyperfluid.Equality.Hash(Extensions));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(NodeTier));
        hash.Add(global::Hyperfluid.Equality.Hash(Pitr));
        hash.Add(global::Hyperfluid.Equality.Hash(PlacementGroup));
        hash.Add(global::Hyperfluid.Equality.Hash(PortForward));
        hash.Add(global::Hyperfluid.Equality.Hash(Restore));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageCapacity));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(VolumeBackend));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
