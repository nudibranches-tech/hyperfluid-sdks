// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>RedTeamFindingConfirmedVariant</c> object.</summary>
public sealed partial record RedTeamFindingConfirmedVariant
{
    /// <summary>The <c>conditions</c> property.</summary>
    [JsonPropertyName("conditions")]
    public required IReadOnlyList<RedTeamCondition> Conditions { get; init; }

    /// <summary>The <c>confidence</c> property.</summary>
    [JsonPropertyName("confidence")]
    public required ConfidenceAssessment Confidence { get; init; }

    /// <summary>The <c>description</c> property.</summary>
    [JsonPropertyName("description")]
    public required string Description { get; init; }

    /// <summary>The <c>evidence</c> property.</summary>
    [JsonPropertyName("evidence")]
    public required IReadOnlyList<EvidenceItem> Evidence { get; init; }

    /// <summary>The <c>execution</c> property.</summary>
    [JsonPropertyName("execution")]
    public required Execution Execution { get; init; }

    /// <summary>The <c>fingerprint</c> property.</summary>
    [JsonPropertyName("fingerprint")]
    public required string Fingerprint { get; init; }

    /// <summary>The <c>intended_behavior</c> property.</summary>
    [JsonPropertyName("intended_behavior")]
    public required string IntendedBehavior { get; init; }

    /// <summary>The <c>remediation</c> property.</summary>
    [JsonPropertyName("remediation")]
    public required Remediation Remediation { get; init; }

    /// <summary>The <c>root_cause</c> property.</summary>
    [JsonPropertyName("root_cause")]
    public required string RootCause { get; init; }

    /// <summary>The <c>severity</c> property.</summary>
    [JsonPropertyName("severity")]
    public required SeverityAssessment Severity { get; init; }

    /// <summary>The <c>title</c> property.</summary>
    [JsonPropertyName("title")]
    public required string Title { get; init; }

    /// <summary>The <c>trace</c> property.</summary>
    [JsonPropertyName("trace")]
    public required IReadOnlyList<TraceStep> Trace { get; init; }

    /// <summary>The <c>verdict</c> property.</summary>
    [JsonPropertyName("verdict")]
    public string Verdict { get; init; } = "confirmed";

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(RedTeamFindingConfirmedVariant? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Conditions, other.Conditions)
        && global::Hyperfluid.Equality.Equal(Confidence, other.Confidence)
        && global::Hyperfluid.Equality.Equal(Description, other.Description)
        && global::Hyperfluid.Equality.Equal(Evidence, other.Evidence)
        && global::Hyperfluid.Equality.Equal(Execution, other.Execution)
        && global::Hyperfluid.Equality.Equal(Fingerprint, other.Fingerprint)
        && global::Hyperfluid.Equality.Equal(IntendedBehavior, other.IntendedBehavior)
        && global::Hyperfluid.Equality.Equal(Remediation, other.Remediation)
        && global::Hyperfluid.Equality.Equal(RootCause, other.RootCause)
        && global::Hyperfluid.Equality.Equal(Severity, other.Severity)
        && global::Hyperfluid.Equality.Equal(Title, other.Title)
        && global::Hyperfluid.Equality.Equal(Trace, other.Trace)
        && global::Hyperfluid.Equality.Equal(Verdict, other.Verdict)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Conditions));
        hash.Add(global::Hyperfluid.Equality.Hash(Confidence));
        hash.Add(global::Hyperfluid.Equality.Hash(Description));
        hash.Add(global::Hyperfluid.Equality.Hash(Evidence));
        hash.Add(global::Hyperfluid.Equality.Hash(Execution));
        hash.Add(global::Hyperfluid.Equality.Hash(Fingerprint));
        hash.Add(global::Hyperfluid.Equality.Hash(IntendedBehavior));
        hash.Add(global::Hyperfluid.Equality.Hash(Remediation));
        hash.Add(global::Hyperfluid.Equality.Hash(RootCause));
        hash.Add(global::Hyperfluid.Equality.Hash(Severity));
        hash.Add(global::Hyperfluid.Equality.Hash(Title));
        hash.Add(global::Hyperfluid.Equality.Hash(Trace));
        hash.Add(global::Hyperfluid.Equality.Hash(Verdict));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
