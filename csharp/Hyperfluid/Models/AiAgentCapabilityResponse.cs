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
/// One capability, as a client lists it.
/// </summary>
public sealed partial record AiAgentCapabilityResponse
{
    /// <summary>
    /// The word a user and the CLI use for it (<c>documents</c>, <c>platform-ops</c>), and the
    /// value to send as <c>speciality</c> when creating it. Named for what a user is
    /// choosing rather than for the CR field it lands in.
    /// </summary>
    [JsonPropertyName("capability")]
    public required string Capability { get; init; }

    /// <summary>
    /// Whether a client should offer it pre-selected: an agent with no capability
    /// registers no dispatch tool and can answer nothing at all.
    /// </summary>
    [JsonPropertyName("default_enabled")]
    public required bool DefaultEnabled { get; init; }

    /// <summary>
    /// One line for a client with no copy of its own. English: a client that
    /// translates its own copy (the console) uses that instead.
    /// </summary>
    [JsonPropertyName("description")]
    public required string Description { get; init; }

    /// <summary>
    /// What the capability is called, and what a correspondent sees when it answers
    /// their mail (#3479). Not translated, on purpose — a name that changed with the
    /// locale of whoever created the agent would make that attribution unstable.
    /// </summary>
    [JsonPropertyName("name")]
    public required string Name { get; init; }

    /// <summary>
    /// Whether this capability answers from a data source, so a client knows to ask
    /// for one. A <c>documents</c> capability created without a dock says "I could not
    /// find anything", which is indistinguishable from an empty corpus.
    /// </summary>
    [JsonPropertyName("needs_data_source")]
    public required bool NeedsDataSource { get; init; }

    /// <summary>
    /// The instructions this capability runs with, before the user's own mission is
    /// layered on top. Read-only, and returned for transparency rather than for a
    /// client to echo: <c>create</c> composes it, and a caller that sends its own is
    /// taken at its word — which is how the two would drift apart.
    /// </summary>
    [JsonPropertyName("preamble")]
    public required string Preamble { get; init; }

    /// <summary>
    /// The commands and tools this capability is given. Informational — <c>create</c>
    /// fills it in — but worth showing: it is the difference between what two
    /// capabilities can actually do.
    /// </summary>
    [JsonPropertyName("tools")]
    public required IReadOnlyList<string> Tools { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(AiAgentCapabilityResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Capability, other.Capability)
        && global::Hyperfluid.Equality.Equal(DefaultEnabled, other.DefaultEnabled)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Name, other.Name)
        && global::Hyperfluid.Equality.Equal(NeedsDataSource, other.NeedsDataSource)
        && global::Hyperfluid.Equality.Equal(Preamble, other.Preamble)
        && global::Hyperfluid.Equality.Equal(Tools, other.Tools)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Capability));
        hash.Add(global::Hyperfluid.Equality.Hash(DefaultEnabled));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Name));
        hash.Add(global::Hyperfluid.Equality.Hash(NeedsDataSource));
        hash.Add(global::Hyperfluid.Equality.Hash(Preamble));
        hash.Add(global::Hyperfluid.Equality.Hash(Tools));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
