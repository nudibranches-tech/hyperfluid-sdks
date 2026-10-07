// this file is @generated
#pragma warning disable CS0612, CS0618 // generated code may use deprecated API
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System;
using System.Collections.Generic;
using System.Text.Json;
using System.Text.Json.Nodes;
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>The <c>CustomDomainAvailabilityResponse</c> object.</summary>
public sealed partial record CustomDomainAvailabilityResponse
{
    /// <summary>
    /// True when the FQDN is well-formed, unclaimed, and covered by a verified domain —
    /// i.e. assigning it now would succeed.
    /// </summary>
    [JsonPropertyName("available")]
    public required bool Available { get; init; }

    /// <summary>The <c>dns_record</c> property.</summary>
    [JsonPropertyName("dns_record")]
    public CustomDomainDnsRecord? DnsRecord { get; init; }

    /// <summary>
    /// The normalised FQDN the rest of the response describes.
    /// </summary>
    [JsonPropertyName("fqdn")]
    public required string Fqdn { get; init; }

    /// <summary>The <c>holder</c> property.</summary>
    [JsonPropertyName("holder")]
    public CustomDomainHolder? Holder { get; init; }

    /// <summary>
    /// True when a <c>Verified</c> domain in this organization covers the FQDN.
    /// </summary>
    [JsonPropertyName("ownership_verified")]
    public required bool OwnershipVerified { get; init; }

    /// <summary>
    /// Why the FQDN cannot be used, when <c>available</c> is false.
    /// </summary>
    [JsonPropertyName("reason")]
    public string? Reason { get; init; }

    /// <summary>
    /// Domain the organization needs to verify to use this FQDN, when it has not.
    /// </summary>
    [JsonPropertyName("required_apex")]
    public string? RequiredApex { get; init; }

    /// <summary>
    /// The verified domain covering the FQDN, when there is one.
    /// </summary>
    [JsonPropertyName("verified_by_apex")]
    public string? VerifiedByApex { get; init; }

    /// <summary>The properties of the JSON object this SDK version does not know, sent back as they came.</summary>
    [JsonExtensionData]
    public IDictionary<string, JsonElement>? AdditionalProperties { get; set; }

    /// <summary>Whether <paramref name="other"/> holds the same values, collections and JSON compared by content.</summary>
    /// <param name="other">The record to compare with.</param>
    /// <returns>Whether the records are equal.</returns>
    public bool Equals(CustomDomainAvailabilityResponse? other) =>
        other is not null
        && global::Hyperfluid.Equality.Equal(Available, other.Available)
        && global::Hyperfluid.Equality.Equal(DnsRecord, other.DnsRecord)
        && global::Hyperfluid.Equality.Equal(Fqdn, other.Fqdn)
        && global::Hyperfluid.Equality.Equal(Holder, other.Holder)
        && global::Hyperfluid.Equality.Equal(OwnershipVerified, other.OwnershipVerified)
        && global::Hyperfluid.Equality.Equal(Reason, other.Reason)
        && global::Hyperfluid.Equality.Equal(RequiredApex, other.RequiredApex)
        && global::Hyperfluid.Equality.Equal(VerifiedByApex, other.VerifiedByApex)
        && global::Hyperfluid.Equality.Equal(AdditionalProperties, other.AdditionalProperties);

    /// <inheritdoc/>
    public override int GetHashCode()
    {
        var hash = new HashCode();
        hash.Add(global::Hyperfluid.Equality.Hash(Available));
        hash.Add(global::Hyperfluid.Equality.Hash(DnsRecord));
        hash.Add(global::Hyperfluid.Equality.Hash(Fqdn));
        hash.Add(global::Hyperfluid.Equality.Hash(Holder));
        hash.Add(global::Hyperfluid.Equality.Hash(OwnershipVerified));
        hash.Add(global::Hyperfluid.Equality.Hash(Reason));
        hash.Add(global::Hyperfluid.Equality.Hash(RequiredApex));
        hash.Add(global::Hyperfluid.Equality.Hash(VerifiedByApex));
        hash.Add(global::Hyperfluid.Equality.Hash(AdditionalProperties));
        return hash.ToHashCode();
    }
}
