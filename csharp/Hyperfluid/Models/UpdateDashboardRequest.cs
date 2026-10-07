// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>UpdateDashboardRequest</c> object.</summary>
public sealed partial record UpdateDashboardRequest
{
    /// <summary>
    /// Attach the dashboard to a Container App (issue #4727). Omit to leave
    /// unchanged; like the refresh interval, it cannot be cleared through this
    /// request.
    /// </summary>
    [JsonPropertyName("container_app_id")]
    public Guid? ContainerAppId { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public string? Name { get; init; }

    /// <summary>
    /// Set to <c>Some(None)</c> semantics via a sentinel is avoided — send the new
    /// interval, or omit to leave unchanged (issue #2958).
    /// </summary>
    [JsonPropertyName("refresh_interval_seconds")]
    public int? RefreshIntervalSeconds { get; init; }

    /// <summary>The <c>status</c> property.</summary>
    [JsonPropertyName("status")]
    public DashboardStatus? Status { get; init; }

    /// <summary>
    /// Full replacement of the variable list when present (issue #2948).
    /// </summary>
    [JsonPropertyName("variables")]
    public IReadOnlyList<DashboardVariable>? Variables { get; init; }

    /// <summary>
    /// Full replacement of the widget list when present (the spec is one
    /// document; partial widget patches are a client-side concern).
    /// </summary>
    [JsonPropertyName("widgets")]
    public IReadOnlyList<DashboardWidget>? Widgets { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(UpdateDashboardRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ContainerAppId, other.ContainerAppId)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(RefreshIntervalSeconds, other.RefreshIntervalSeconds)
        && global::Hyperfluid.Equality.Equal(Status, other.Status)
        && global::Hyperfluid.Equality.Equal(Variables, other.Variables)
        && global::Hyperfluid.Equality.Equal(Widgets, other.Widgets)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ContainerAppId));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(RefreshIntervalSeconds));
        hash.Add(global::Hyperfluid.Equality.Hash(Status));
        hash.Add(global::Hyperfluid.Equality.Hash(Variables));
        hash.Add(global::Hyperfluid.Equality.Hash(Widgets));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
