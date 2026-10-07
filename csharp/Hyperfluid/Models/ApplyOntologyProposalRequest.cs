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
/// Body for <c>POST /ontology/apply</c> — the reviewed proposal plus the
/// grounding (data dock/catalog/schema) every object type it creates is
/// stamped with.
/// </summary>
public sealed partial record ApplyOntologyProposalRequest
{
    /// <summary>The <c>catalog</c> property.</summary>
    [JsonPropertyName("catalog")]
    public required string Catalog { get; init; }

    /// <summary>The <c>data_dock_id</c> property.</summary>
    [JsonPropertyName("data_dock_id")]
    public required Guid DataDockId { get; init; }

    /// <summary>The <c>proposal</c> property.</summary>
    [JsonPropertyName("proposal")]
    public required OntologyProposal Proposal { get; init; }

    /// <summary>The <c>schema</c> property.</summary>
    [JsonPropertyName("schema")]
    public required string Schema { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ApplyOntologyProposalRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Catalog, other.Catalog)
        && global::Hyperfluid.Equality.Equal(DataDockId, other.DataDockId)
        && global::Hyperfluid.Equality.Equal(Proposal, other.Proposal)
        && global::Hyperfluid.Equality.Equal(Schema, other.Schema)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Catalog));
        hash.Add(global::Hyperfluid.Equality.Hash(DataDockId));
        hash.Add(global::Hyperfluid.Equality.Hash(Proposal));
        hash.Add(global::Hyperfluid.Equality.Hash(Schema));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
