// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>DomainVerificationResponse</c> object.</summary>
public sealed partial record DomainVerificationResponse
{
    /// <summary>
    /// Apex domain being verified, e.g. <c>acme.com</c>.
    /// </summary>
    [JsonPropertyName("apex")]
    public required string Apex { get; init; }

    /// <summary>
    /// ContainerApps in the same org that have a <c>customDomain</c> falling under this apex.
    /// Always empty in list responses to avoid N+1 K8s calls — populated on detail only.
    /// </summary>
    [JsonPropertyName("appsUsing")]
    public IReadOnlyList<AppUsageRef>? AppsUsing { get; init; }

    /// <summary>The <c>createdAt</c> property.</summary>
    [JsonPropertyName("createdAt")]
    public required DateTimeOffset CreatedAt { get; init; }

    /// <summary>
    /// Pre-computed DNS record name where the user must place the TXT challenge,
    /// e.g. <c>_hyperfluid-challenge.acme.com</c>.
    /// </summary>
    [JsonPropertyName("expectedTxtRecord")]
    public required string ExpectedTxtRecord { get; init; }

    /// <summary>
    /// Pre-computed TXT value the user must publish, e.g.
    /// <c>hyperfluid-domain-verification=ABCD1234...</c>.
    /// </summary>
    [JsonPropertyName("expectedTxtValue")]
    public required string ExpectedTxtValue { get; init; }

    /// <summary>The <c>id</c> property.</summary>
    [JsonPropertyName("id")]
    public required Guid Id { get; init; }

    /// <summary>
    /// Error from the most recent failed poll. Cleared on success.
    /// </summary>
    [JsonPropertyName("lastCheckError")]
    public string? LastCheckError { get; init; }

    /// <summary>
    /// Timestamp of the most recent poll attempt (regardless of outcome).
    /// </summary>
    [JsonPropertyName("lastCheckedAt")]
    public DateTimeOffset? LastCheckedAt { get; init; }

    /// <summary>The <c>organizationId</c> property.</summary>
    [JsonPropertyName("organizationId")]
    public required Guid OrganizationId { get; init; }

    /// <summary>The <c>state</c> property.</summary>
    [JsonPropertyName("state")]
    public required DomainVerificationStateDto State { get; init; }

    /// <summary>
    /// Timestamp at which ownership was successfully verified.
    /// </summary>
    [JsonPropertyName("verifiedAt")]
    public DateTimeOffset? VerifiedAt { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(DomainVerificationResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Apex, other.Apex)
        && global::Hyperfluid.Equality.Equal(AppsUsing, other.AppsUsing)
        && global::Hyperfluid.Equality.Equal(CreatedAt, other.CreatedAt)
        && global::Hyperfluid.Equality.Equal(ExpectedTxtRecord, other.ExpectedTxtRecord)
        && global::Hyperfluid.Equality.Equal(ExpectedTxtValue, other.ExpectedTxtValue)
        && global::Hyperfluid.Equality.Equal(Id, other.Id)
        && global::Hyperfluid.Equality.Equal(LastCheckError, other.LastCheckError)
        && global::Hyperfluid.Equality.Equal(LastCheckedAt, other.LastCheckedAt)
        && global::Hyperfluid.Equality.Equal(OrganizationId, other.OrganizationId)
        && global::Hyperfluid.Equality.Equal(State, other.State)
        && global::Hyperfluid.Equality.Equal(VerifiedAt, other.VerifiedAt)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Apex));
        hash.Add(global::Hyperfluid.Equality.Hash(AppsUsing));
        hash.Add(global::Hyperfluid.Equality.Hash(CreatedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpectedTxtRecord));
        hash.Add(global::Hyperfluid.Equality.Hash(ExpectedTxtValue));
        hash.Add(global::Hyperfluid.Equality.Hash(Id));
        hash.Add(global::Hyperfluid.Equality.Hash(LastCheckError));
        hash.Add(global::Hyperfluid.Equality.Hash(LastCheckedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(OrganizationId));
        hash.Add(global::Hyperfluid.Equality.Hash(State));
        hash.Add(global::Hyperfluid.Equality.Hash(VerifiedAt));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
