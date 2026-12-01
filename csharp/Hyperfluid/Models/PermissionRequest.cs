// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>PermissionRequest</c> object.</summary>
public sealed partial record PermissionRequest
{
    /// <summary>
    /// Hours the access lasts once applied, 1 to 720; absent means it does not
    /// expire. An organization-wide role cannot expire.
    /// </summary>
    [JsonPropertyName("duration_hours")]
    public int? DurationHours { get; init; }

    /// <summary>The <c>resource_type</c> property.</summary>
    [JsonPropertyName("resource_type")]
    public string? ResourceType { get; init; }

    /// <summary>
    /// Pins the access to one resource, as the Access view of that resource does.
    /// </summary>
    [JsonPropertyName("resource_uuid")]
    public Guid? ResourceUuid { get; init; }

    /// <summary>
    /// Resource-tree path the access is limited to; absent means the whole
    /// organization.
    /// </summary>
    [JsonPropertyName("scope_path")]
    public string? ScopePath { get; init; }

    /// <summary>The <c>target</c> property.</summary>
    [JsonPropertyName("target")]
    public required PermissionTarget Target { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(PermissionRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(DurationHours, other.DurationHours)
        && global::Hyperfluid.Equality.Equal(ResourceType, other.ResourceType)
        && global::Hyperfluid.Equality.Equal(ResourceUuid, other.ResourceUuid)
        && global::Hyperfluid.Equality.Equal(ScopePath, other.ScopePath)
        && global::Hyperfluid.Equality.Equal(Target, other.Target)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(DurationHours));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceType));
        hash.Add(global::Hyperfluid.Equality.Hash(ResourceUuid));
        hash.Add(global::Hyperfluid.Equality.Hash(ScopePath));
        hash.Add(global::Hyperfluid.Equality.Hash(Target));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
