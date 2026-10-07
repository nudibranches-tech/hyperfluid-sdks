// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ManagedPostgresqlBackupCrdResponse</c> object.</summary>
public sealed partial record ManagedPostgresqlBackupCrdResponse
{
    /// <summary>The <c>backup_id</c> property.</summary>
    [JsonPropertyName("backup_id")]
    public string? BackupId { get; init; }

    /// <summary>The <c>backup_name</c> property.</summary>
    [JsonPropertyName("backup_name")]
    public string? BackupName { get; init; }

    /// <summary>The <c>cluster_name</c> property.</summary>
    [JsonPropertyName("cluster_name")]
    public required string ClusterName { get; init; }

    /// <summary>The <c>cnpg_backup_name</c> property.</summary>
    [JsonPropertyName("cnpg_backup_name")]
    public string? CnpgBackupName { get; init; }

    /// <summary>The <c>error</c> property.</summary>
    [JsonPropertyName("error")]
    public string? Error { get; init; }

    /// <summary>The <c>method</c> property.</summary>
    [JsonPropertyName("method")]
    public required string Method { get; init; }

    /// <summary>The <c>phase</c> property.</summary>
    [JsonPropertyName("phase")]
    public string? Phase { get; init; }

    /// <summary>The <c>started_at</c> property.</summary>
    [JsonPropertyName("started_at")]
    public string? StartedAt { get; init; }

    /// <summary>The <c>stopped_at</c> property.</summary>
    [JsonPropertyName("stopped_at")]
    public string? StoppedAt { get; init; }

    /// <summary>The <c>target</c> property.</summary>
    [JsonPropertyName("target")]
    public string? Target { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ManagedPostgresqlBackupCrdResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(BackupId, other.BackupId)
        && global::Hyperfluid.Equality.Equal(BackupName, other.BackupName)
        && global::Hyperfluid.Equality.Equal(ClusterName, other.ClusterName)
        && global::Hyperfluid.Equality.Equal(CnpgBackupName, other.CnpgBackupName)
        && global::Hyperfluid.Equality.Equal(Error, other.Error)
        && global::Hyperfluid.Equality.Equal(Method, other.Method)
        && global::Hyperfluid.Equality.Equal(Phase, other.Phase)
        && global::Hyperfluid.Equality.Equal(StartedAt, other.StartedAt)
        && global::Hyperfluid.Equality.Equal(StoppedAt, other.StoppedAt)
        && global::Hyperfluid.Equality.Equal(Target, other.Target)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(BackupId));
        hash.Add(global::Hyperfluid.Equality.Hash(BackupName));
        hash.Add(global::Hyperfluid.Equality.Hash(ClusterName));
        hash.Add(global::Hyperfluid.Equality.Hash(CnpgBackupName));
        hash.Add(global::Hyperfluid.Equality.Hash(Error));
        hash.Add(global::Hyperfluid.Equality.Hash(Method));
        hash.Add(global::Hyperfluid.Equality.Hash(Phase));
        hash.Add(global::Hyperfluid.Equality.Hash(StartedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(StoppedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Target));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
