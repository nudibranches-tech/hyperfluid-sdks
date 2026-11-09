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
/// Inbound email pipeline request: extract attachments from incoming emails and land to S3.
/// Transport-agnostic — the <c>source</c> config determines how emails are received (IMAP, SMTP, etc.)
/// </summary>
public sealed partial record CreateInboundEmailPipelineRequest
{
    /// <summary>
    /// Optional allowlist of sender patterns. When non-empty, only emails whose
    /// <c>From</c> address matches at least one pattern are processed; all others are
    /// skipped and marked as seen without uploading attachments.
    /// </summary>
    [JsonPropertyName("allowed_senders")]
    public IReadOnlyList<SenderPattern>? AllowedSenders { get; init; }

    /// <summary>The <c>decision</c> property.</summary>
    [JsonPropertyName("decision")]
    public DecideStepConfig? Decision { get; init; }

    /// <summary>The <c>destination</c> property.</summary>
    [JsonPropertyName("destination")]
    public required InboundEmailDestinationConfig Destination { get; init; }

    /// <summary>The <c>extraction</c> property.</summary>
    [JsonPropertyName("extraction")]
    public InboundEmailExtractionConfig? Extraction { get; init; }

    /// <summary>The <c>pipeline</c> property.</summary>
    [JsonPropertyName("pipeline")]
    public required PipelineMetadata Pipeline { get; init; }

    /// <summary>The <c>security</c> property.</summary>
    [JsonPropertyName("security")]
    public InboundEmailSecurityConfig? Security { get; init; }

    /// <summary>The <c>source</c> property.</summary>
    [JsonPropertyName("source")]
    public required InboundEmailSourceConfig Source { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CreateInboundEmailPipelineRequest? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(AllowedSenders, other.AllowedSenders)
        && global::Hyperfluid.Equality.Equal(Decision, other.Decision)
        && global::Hyperfluid.Equality.Equal(Destination, other.Destination)
        && global::Hyperfluid.Equality.Equal(Extraction, other.Extraction)
        && global::Hyperfluid.Equality.Equal(Pipeline, other.Pipeline)
        && global::Hyperfluid.Equality.Equal(Security, other.Security)
        && global::Hyperfluid.Equality.Equal(Source, other.Source)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(AllowedSenders));
        hash.Add(global::Hyperfluid.Equality.Hash(Decision));
        hash.Add(global::Hyperfluid.Equality.Hash(Destination));
        hash.Add(global::Hyperfluid.Equality.Hash(Extraction));
        hash.Add(global::Hyperfluid.Equality.Hash(Pipeline));
        hash.Add(global::Hyperfluid.Equality.Hash(Security));
        hash.Add(global::Hyperfluid.Equality.Hash(Source));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
