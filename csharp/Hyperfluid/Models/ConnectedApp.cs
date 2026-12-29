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
/// An app signed in as the caller, or that they approved.
/// </summary>
public sealed partial record ConnectedApp
{
    /// <summary>
    /// When the caller approved the app, if they did.
    /// </summary>
    [JsonPropertyName("approved_at")]
    public DateTimeOffset? ApprovedAt { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required ConnectedAppId Id { get; init; }

    /// <summary>
    /// Most recently used first. Empty for an app that is approved but signed
    /// in nowhere: its next sign-in does not ask for approval.
    /// </summary>
    [JsonPropertyName("sessions")]
    public required IReadOnlyList<ConnectedAppSession> Sessions { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(ConnectedApp? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(ApprovedAt, other.ApprovedAt)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(Sessions, other.Sessions)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(ApprovedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(Sessions));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
