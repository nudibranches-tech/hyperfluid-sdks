// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// Result of persisting an [<c>OntologyProposal</c>] — counts only, not the
/// created rows themselves (the caller re-lists if it needs them). An
/// existing <c>api_name</c> (object type or link type) is skipped rather than
/// failing the whole batch, so re-applying a proposal after editing it is
/// safe.
/// </summary>
public sealed partial record AppliedProposal
{
    /// <summary>The <c>link_types_created</c> property.</summary>
    [JsonPropertyName("link_types_created")]
    public required long LinkTypesCreated { get; init; }

    /// <summary>The <c>link_types_skipped</c> property.</summary>
    [JsonPropertyName("link_types_skipped")]
    public required long LinkTypesSkipped { get; init; }

    /// <summary>The <c>object_types_created</c> property.</summary>
    [JsonPropertyName("object_types_created")]
    public required long ObjectTypesCreated { get; init; }

    /// <summary>The <c>object_types_skipped</c> property.</summary>
    [JsonPropertyName("object_types_skipped")]
    public required long ObjectTypesSkipped { get; init; }

    /// <summary>The <c>properties_created</c> property.</summary>
    [JsonPropertyName("properties_created")]
    public required long PropertiesCreated { get; init; }

    /// <summary>
    /// Properties dropped by the apply-side sanitation (invalid <c>api_name</c>,
    /// or belonging to a dropped object type).
    /// </summary>
    [JsonPropertyName("properties_skipped")]
    public required long PropertiesSkipped { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AppliedProposal? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(LinkTypesCreated, other.LinkTypesCreated)
        && global::Hyperfluid.Equality.Equal(LinkTypesSkipped, other.LinkTypesSkipped)
        && global::Hyperfluid.Equality.Equal(ObjectTypesCreated, other.ObjectTypesCreated)
        && global::Hyperfluid.Equality.Equal(ObjectTypesSkipped, other.ObjectTypesSkipped)
        && global::Hyperfluid.Equality.Equal(PropertiesCreated, other.PropertiesCreated)
        && global::Hyperfluid.Equality.Equal(PropertiesSkipped, other.PropertiesSkipped)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(LinkTypesCreated));
        hash.Add(global::Hyperfluid.Equality.Hash(LinkTypesSkipped));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectTypesCreated));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectTypesSkipped));
        hash.Add(global::Hyperfluid.Equality.Hash(PropertiesCreated));
        hash.Add(global::Hyperfluid.Equality.Hash(PropertiesSkipped));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
