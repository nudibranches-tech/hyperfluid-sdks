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
/// Result of executing an [<c>ActionType</c>] — the DML ran (and was audited via
/// query history); this reports the outcome, not the affected rows.
/// </summary>
public sealed partial record ActionResult
{
    /// <summary>The <c>action_type_id</c> property.</summary>
    [JsonPropertyName("action_type_id")]
    public required Guid ActionTypeId { get; init; }

    /// <summary>The <c>executed</c> property.</summary>
    [JsonPropertyName("executed")]
    public required bool Executed { get; init; }

    /// <summary>The <c>message</c> property.</summary>
    [JsonPropertyName("message")]
    public required string Message { get; init; }

    /// <summary>The <c>operation</c> property.</summary>
    [JsonPropertyName("operation")]
    public required string Operation { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ActionResult? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ActionTypeId, other.ActionTypeId)
        && global::Hyperfluid.Equality.Equal(Executed, other.Executed)
        && global::Hyperfluid.Equality.Equal(Message, other.Message)
        && global::Hyperfluid.Equality.Equal(Operation, other.Operation)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ActionTypeId));
        hash.Add(global::Hyperfluid.Equality.Hash(Executed));
        hash.Add(global::Hyperfluid.Equality.Hash(Message));
        hash.Add(global::Hyperfluid.Equality.Hash(Operation));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
