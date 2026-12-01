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
/// A session of the caller's without a console id: still waiting for the
/// operator to register it, or refused (an owner it does not resolve, a CR
/// outside its environment's namespace…). It is addressed by its CR name under
/// <c>/sessions/by-name/{name}</c>, for deletion and, once refused, retry only.
/// </summary>
public sealed partial record CodeUnregisteredDto
{
    /// <summary>The <c>conditions</c> property.</summary>
    [JsonPropertyName("conditions")]
    public required IReadOnlyList<CodeSessionConditionDto> Conditions { get; init; }

    /// <summary>
    /// What the operator reported, when it wrote something.
    /// </summary>
    [JsonPropertyName("message")]
    public string? Message { get; init; }

    /// <summary>
    /// Its last activity is under two minutes old (the server's clock): a
    /// pending one is worth polling for.
    /// </summary>
    [JsonPropertyName("recent")]
    public required bool Recent { get; init; }

    /// <summary>
    /// A retry was requested and the operator has not acted on it yet (for
    /// at most two minutes).
    /// </summary>
    [JsonPropertyName("retry_pending")]
    public required bool RetryPending { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required CodeUnregisteredState State { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CodeUnregisteredDto? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Conditions, other.Conditions)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Recent, other.Recent)
        && global::Hyperfluid.Equality.Equal(RetryPending, other.RetryPending)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Conditions));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Recent));
        hash.Add(global::Hyperfluid.Equality.Hash(RetryPending));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
