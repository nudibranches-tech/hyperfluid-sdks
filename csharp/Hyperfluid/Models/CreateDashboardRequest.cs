// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CreateDashboardRequest</c> object.</summary>
public sealed partial record CreateDashboardRequest
{
    /// <summary>
    /// Attach the dashboard to a Container App of the same organization and
    /// Harbor (issue #4727).
    /// </summary>
    [JsonPropertyName("container_app_id")]
    public Guid? ContainerAppId { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public string? Description { get; init; }

    /// <summary>The <c>name</c> property.</summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>The <c>refresh_interval_seconds</c> property.</summary>
    [JsonPropertyName("refresh_interval_seconds")]
    public int? RefreshIntervalSeconds { get; init; }

    /// <summary>The <c>variables</c> property.</summary>
    [JsonPropertyName("variables")]
    public IReadOnlyList<DashboardVariable>? Variables { get; init; }

    /// <summary>The <c>widgets</c> property.</summary>
    [JsonPropertyName("widgets")]
    public IReadOnlyList<DashboardWidget>? Widgets { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateDashboardRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ContainerAppId, other.ContainerAppId)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(RefreshIntervalSeconds, other.RefreshIntervalSeconds)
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
        hash.Add(global::Hyperfluid.Equality.Hash(Variables));
        hash.Add(global::Hyperfluid.Equality.Hash(Widgets));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
