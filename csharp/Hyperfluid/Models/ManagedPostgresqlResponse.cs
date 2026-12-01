// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ManagedPostgresqlResponse</c> object.</summary>
public sealed partial record ManagedPostgresqlResponse
{
    /// <summary>
    /// How long this database may go without shipping a WAL segment, in
    /// seconds — its worst-case recovery point objective while idle.
    /// </summary>
    /// <remarks>
    /// This is the value the running cluster is configured with, not the one
    /// its spec asks for, so it bounds a point-in-time restore picker on a fact
    /// rather than on an assumption. <c>0</c> means no forced segment switch, so
    /// nothing bounds the lag on an idle database; <c>null</c> means the platform
    /// has nothing to say — the database archives nowhere, or the operator has
    /// not reported on it yet.
    /// </remarks>
    [JsonPropertyName("archive_interval_seconds")]
    public int? ArchiveIntervalSeconds { get; init; }

    /// <summary>The <c>backup_policy</c> property.</summary>
    [JsonPropertyName("backup_policy")]
    public required string BackupPolicy { get; init; }

    /// <summary>The <c>backup_schedule</c> property.</summary>
    [JsonPropertyName("backup_schedule")]
    public string? BackupSchedule { get; init; }

    /// <summary>The <c>backup_schedule_suspend</c> property.</summary>
    [JsonPropertyName("backup_schedule_suspend")]
    public required bool BackupScheduleSuspend { get; init; }

    /// <summary>The <c>backup_schedule_target</c> property.</summary>
    [JsonPropertyName("backup_schedule_target")]
    public string? BackupScheduleTarget { get; init; }

    /// <summary>The <c>conditions</c> property.</summary>
    [JsonPropertyName("conditions")]
    public JsonNode? Conditions { get; init; }

    /// <summary>The <c>configuration</c> property.</summary>
    [JsonPropertyName("configuration")]
    public required string Configuration { get; init; }

    /// <summary>The <c>created_at</c> property.</summary>
    [JsonPropertyName("created_at")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>The <c>current_primary</c> property.</summary>
    [JsonPropertyName("current_primary")]
    public string? CurrentPrimary { get; init; }

    /// <summary>The <c>database_name</c> property.</summary>
    [JsonPropertyName("database_name")]
    public required string DatabaseName { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>
    /// Archives this database wrote before it moved to another backup target,
    /// each restorable to a point inside its span until <c>expires_at</c>.
    /// </summary>
    [JsonPropertyName("earlier_recovery_windows")]
    public IReadOnlyList<EarlierRecoveryWindow>? EarlierRecoveryWindows { get; init; }

    /// <summary>The <c>engine</c> property.</summary>
    [JsonPropertyName("engine")]
    public required string Engine { get; init; }

    /// <summary>The <c>external_endpoint</c> property.</summary>
    [JsonPropertyName("external_endpoint")]
    public string? ExternalEndpoint { get; init; }

    /// <summary>
    /// What barman says can actually be restored. All three are <c>null</c> on a
    /// database that archives nowhere; <c>first_recoverability_point</c> and
    /// <c>last_successful_backup_time</c> are both <c>null</c> on one that archives WAL
    /// and has never had a base backup — which is not restorable, however
    /// healthy its archiver looks. Right after a move to another target, the
    /// last backup is the earlier archive's until the new one has its own.
    /// </summary>
    [JsonPropertyName("first_recoverability_point")]
    public DateTimeOffset? FirstRecoverabilityPoint { get; init; }

    /// <summary>The <c>harbor_id</c> property.</summary>
    [JsonPropertyName("harbor_id")]
    public required Guid HarborId { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>The <c>instances</c> property.</summary>
    [JsonPropertyName("instances")]
    public required int Instances { get; init; }

    /// <summary>The <c>last_failed_backup_time</c> property.</summary>
    [JsonPropertyName("last_failed_backup_time")]
    public DateTimeOffset? LastFailedBackupTime { get; init; }

    /// <summary>The <c>last_successful_backup_time</c> property.</summary>
    [JsonPropertyName("last_successful_backup_time")]
    public DateTimeOffset? LastSuccessfulBackupTime { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>node_tier</c> property.</summary>
    [JsonPropertyName("node_tier")]
    public required string NodeTier { get; init; }

    /// <summary>The <c>organization_id</c> property.</summary>
    [JsonPropertyName("organization_id")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public string? Phase { get; init; }

    /// <summary>The <c>placement</c> property.</summary>
    [JsonPropertyName("placement")]
    public WorkloadPlacementView? Placement { get; init; }

    /// <summary>The <c>read_endpoint</c> property.</summary>
    [JsonPropertyName("read_endpoint")]
    public string? ReadEndpoint { get; init; }

    /// <summary>The <c>ready_instances</c> property.</summary>
    [JsonPropertyName("ready_instances")]
    public required int ReadyInstances { get; init; }

    /// <summary>The <c>slug</c> property.</summary>
    [JsonPropertyName("slug")]
    public required string Slug { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public ResourceOrigin? Source { get; init; }

    /// <summary>The <c>storage_size</c> property.</summary>
    [JsonPropertyName("storage_size")]
    public required string StorageSize { get; init; }

    /// <summary>The <c>tags</c> property.</summary>
    [JsonPropertyName("tags")]
    public required IReadOnlyList<string> Tags { get; init; }

    /// <summary>The <c>updated_at</c> property.</summary>
    [JsonPropertyName("updated_at")]
    public required DateTimeOffset UpdatedAt { get; init; }

    /// <summary>The <c>version</c> property.</summary>
    [JsonPropertyName("version")]
    public required string Version { get; init; }

    /// <summary>The <c>write_endpoint</c> property.</summary>
    [JsonPropertyName("write_endpoint")]
    public string? WriteEndpoint { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ManagedPostgresqlResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ArchiveIntervalSeconds, other.ArchiveIntervalSeconds)
        && global::Hyperfluid.Equality.Equal(BackupPolicy, other.BackupPolicy)
        && global::Hyperfluid.Equality.Equal(BackupSchedule, other.BackupSchedule)
        && global::Hyperfluid.Equality.Equal(BackupScheduleSuspend, other.BackupScheduleSuspend)
        && global::Hyperfluid.Equality.Equal(BackupScheduleTarget, other.BackupScheduleTarget)
        && global::Hyperfluid.Equality.Equal(Conditions, other.Conditions)
        && global::Hyperfluid.Equality.Equal(Configuration, other.Configuration)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(CurrentPrimary, other.CurrentPrimary)
        && global::Hyperfluid.Equality.Equal(DatabaseName, other.DatabaseName)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(EarlierRecoveryWindows, other.EarlierRecoveryWindows)
        && global::Hyperfluid.Equality.Equal(Engine, other.Engine)
        && global::Hyperfluid.Equality.Equal(ExternalEndpoint, other.ExternalEndpoint)
        && global::Hyperfluid.Equality.Equal(FirstRecoverabilityPoint, other.FirstRecoverabilityPoint)
        && global::Hyperfluid.Equality.Equal(HarborId, other.HarborId)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Instances, other.Instances)
        && global::Hyperfluid.Equality.Equal(LastFailedBackupTime, other.LastFailedBackupTime)
        && global::Hyperfluid.Equality.Equal(LastSuccessfulBackupTime, other.LastSuccessfulBackupTime)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(NodeTier, other.NodeTier)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(Placement, other.Placement)
        && global::Hyperfluid.Equality.Equal(ReadEndpoint, other.ReadEndpoint)
        && global::Hyperfluid.Equality.Equal(ReadyInstances, other.ReadyInstances)
        && global::Hyperfluid.Equality.Equal(Slug, other.Slug)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(StorageSize, other.StorageSize)
        && global::Hyperfluid.Equality.Equal(Tags, other.Tags)
        && global::Hyperfluid.Equality.Equal(UpdatedAt, other.UpdatedAt)
        && global::Hyperfluid.Equality.Equal(Version, other.Version)
        && global::Hyperfluid.Equality.Equal(WriteEndpoint, other.WriteEndpoint)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ArchiveIntervalSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(BackupPolicy));
        hash.Add(global::Hyperfluid.Equality.Hash(BackupSchedule));
        hash.Add(global::Hyperfluid.Equality.Hash(BackupScheduleSuspend));
        hash.Add(global::Hyperfluid.Equality.Hash(BackupScheduleTarget));
        hash.Add(global::Hyperfluid.Equality.Hash(Conditions));
        hash.Add(global::Hyperfluid.Equality.Hash(Configuration));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(CurrentPrimary));
        hash.Add(global::Hyperfluid.Equality.Hash(DatabaseName));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(EarlierRecoveryWindows));
        hash.Add(global::Hyperfluid.Equality.Hash(Engine));
        hash.Add(global::Hyperfluid.Equality.Hash(ExternalEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(FirstRecoverabilityPoint));
        hash.Add(global::Hyperfluid.Equality.Hash(HarborId));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Instances));
        hash.Add(global::Hyperfluid.Equality.Hash(LastFailedBackupTime));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSuccessfulBackupTime));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(NodeTier));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(Placement));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadyInstances));
        hash.Add(global::Hyperfluid.Equality.Hash(Slug));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(StorageSize));
        hash.Add(global::Hyperfluid.Equality.Hash(Tags));
        hash.Add(global::Hyperfluid.Equality.Hash(UpdatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Version));
        hash.Add(global::Hyperfluid.Equality.Hash(WriteEndpoint));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
