// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>ArgocdApplicationDetail</c> object.</summary>
public sealed partial record ArgocdApplicationDetail
{
    /// <summary>The <c>app_namespace</c> property.</summary>
    [JsonPropertyName("app_namespace")]
    public string? AppNamespace { get; init; }

    /// <summary>The <c>auto_sync</c> property.</summary>
    [JsonPropertyName("auto_sync")]
    public required ArgocdAutoSync AutoSync { get; init; }

    /// <summary>The <c>container_apps</c> property.</summary>
    [JsonPropertyName("container_apps")]
    public required IReadOnlyList<ArgocdDeployedContainerApp> ContainerApps { get; init; }

    /// <summary>The <c>health</c> property.</summary>
    [JsonPropertyName("health")]
    public required ArgocdHealthStatus Health { get; init; }

    /// <summary>
    /// Argo CD's instance name: <c>name</c>, or <c>&lt;namespace&gt;_&lt;name&gt;</c>.
    /// </summary>
    [JsonPropertyName("instance")]
    public required string Instance { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>operation</c> property.</summary>
    [JsonPropertyName("operation")]
    public ArgocdOperationInfo? Operation { get; init; }

    /// <summary>The <c>origin</c> property.</summary>
    [JsonPropertyName("origin")]
    public required ArgocdOrigin Origin { get; init; }

    /// <summary>The <c>read_only_reason</c> property.</summary>
    [JsonPropertyName("read_only_reason")]
    public ArgocdReadOnlyReason? ReadOnlyReason { get; init; }

    /// <summary>The <c>revision_locked_reason</c> property.</summary>
    [JsonPropertyName("revision_locked_reason")]
    public ArgocdRevisionLockedReason? RevisionLockedReason { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required ArgocdSourceInfo Source { get; init; }

    /// <summary>The <c>sync</c> property.</summary>
    [JsonPropertyName("sync")]
    public required ArgocdSyncStatus Sync { get; init; }

    /// <summary>
    /// Link to the application in the Argo CD UI.
    /// </summary>
    [JsonPropertyName("ui_url")]
    public required string UiUrl { get; init; }

    /// <summary>
    /// Only a standalone application that is not read-only can be deleted.
    /// </summary>
    [JsonPropertyName("can_delete")]
    public required bool CanDelete { get; init; }

    /// <summary>The <c>last_sync</c> property.</summary>
    [JsonPropertyName("last_sync")]
    public ArgocdLastSync? LastSync { get; init; }

    /// <summary>The <c>notice</c> property.</summary>
    [JsonPropertyName("notice")]
    public ArgocdNotice? Notice { get; init; }

    /// <summary>The <c>revision_override</c> property.</summary>
    [JsonPropertyName("revision_override")]
    public ArgocdRevisionOverride? RevisionOverride { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ArgocdApplicationDetail? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AppNamespace, other.AppNamespace)
        && global::Hyperfluid.Equality.Equal(AutoSync, other.AutoSync)
        && global::Hyperfluid.Equality.Equal(ContainerApps, other.ContainerApps)
        && global::Hyperfluid.Equality.Equal(Health, other.Health)
        && global::Hyperfluid.Equality.Equal(Instance, other.Instance)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(Operation, other.Operation)
        && global::Hyperfluid.Equality.Equal(Origin, other.Origin)
        && global::Hyperfluid.Equality.Equal(ReadOnlyReason, other.ReadOnlyReason)
        && global::Hyperfluid.Equality.Equal(RevisionLockedReason, other.RevisionLockedReason)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(Sync, other.Sync)
        && global::Hyperfluid.Equality.Equal(UiUrl, other.UiUrl)
        && global::Hyperfluid.Equality.Equal(CanDelete, other.CanDelete)
        && global::Hyperfluid.Equality.Equal(LastSync, other.LastSync)
        && global::Hyperfluid.Equality.Equal(Notice, other.Notice)
        && global::Hyperfluid.Equality.Equal(RevisionOverride, other.RevisionOverride)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AppNamespace));
        hash.Add(global::Hyperfluid.Equality.Hash(AutoSync));
        hash.Add(global::Hyperfluid.Equality.Hash(ContainerApps));
        hash.Add(global::Hyperfluid.Equality.Hash(Health));
        hash.Add(global::Hyperfluid.Equality.Hash(Instance));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(Operation));
        hash.Add(global::Hyperfluid.Equality.Hash(Origin));
        hash.Add(global::Hyperfluid.Equality.Hash(ReadOnlyReason));
        hash.Add(global::Hyperfluid.Equality.Hash(RevisionLockedReason));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(Sync));
        hash.Add(global::Hyperfluid.Equality.Hash(UiUrl));
        hash.Add(global::Hyperfluid.Equality.Hash(CanDelete));
        hash.Add(global::Hyperfluid.Equality.Hash(LastSync));
        hash.Add(global::Hyperfluid.Equality.Hash(Notice));
        hash.Add(global::Hyperfluid.Equality.Hash(RevisionOverride));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
