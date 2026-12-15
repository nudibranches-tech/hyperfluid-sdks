// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What a proposal is about: the Spec's behaviour, or how its Screens look, are laid out, flow and
/// read (UX revision 9.6, W4-7).
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ProposalKind>))]
public readonly partial record struct ProposalKind(string Value) : IStringEnum<ProposalKind>
{
    /// <summary><c>spec</c></summary>
    public static ProposalKind Spec { get; } = new("spec");

    /// <summary><c>screen</c></summary>
    public static ProposalKind Screen { get; } = new("screen");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "spec" or "screen";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>spec</c></summary>
        public const string Spec = "spec";

        /// <summary><c>screen</c></summary>
        public const string Screen = "screen";
    }

    static ProposalKind IStringEnum<ProposalKind>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ProposalKind(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
