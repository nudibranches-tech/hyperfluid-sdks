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
/// The full AI-proposed semantic model, returned by <c>generate</c> and the
/// request body <c>apply</c> persists (after the user has reviewed/edited it).
/// </summary>
public sealed partial record OntologyProposal
{
    /// <summary>The <c>link_types</c> property.</summary>
    [JsonPropertyName("link_types")]
    public IReadOnlyList<ProposedLinkType>? LinkTypes { get; init; }

    /// <summary>
    /// Copilot commentary (assumptions, caveats), shown to the reviewer.
    /// </summary>
    [JsonPropertyName("notes")]
    public string? Notes { get; init; }

    /// <summary>The <c>object_types</c> property.</summary>
    [JsonPropertyName("object_types")]
    public required IReadOnlyList<ProposedObjectType> ObjectTypes { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(OntologyProposal? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(LinkTypes, other.LinkTypes)
        && global::Hyperfluid.Equality.Equal(Notes, other.Notes)
        && global::Hyperfluid.Equality.Equal(ObjectTypes, other.ObjectTypes)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(LinkTypes));
        hash.Add(global::Hyperfluid.Equality.Hash(Notes));
        hash.Add(global::Hyperfluid.Equality.Hash(ObjectTypes));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
