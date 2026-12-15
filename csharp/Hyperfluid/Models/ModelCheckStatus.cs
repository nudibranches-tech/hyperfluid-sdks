// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// What the check of a model came to.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ModelCheckStatus>))]
public readonly partial record struct ModelCheckStatus(string Value) : IStringEnum<ModelCheckStatus>
{
    /// <summary><c>accepted</c></summary>
    public static ModelCheckStatus Accepted { get; } = new("accepted");

    /// <summary><c>refused</c></summary>
    public static ModelCheckStatus Refused { get; } = new("refused");

    /// <summary><c>secret_missing</c></summary>
    public static ModelCheckStatus SecretMissing { get; } = new("secret_missing");

    /// <summary><c>not_ready</c></summary>
    public static ModelCheckStatus NotReady { get; } = new("not_ready");

    /// <summary><c>unsupported</c></summary>
    public static ModelCheckStatus Unsupported { get; } = new("unsupported");

    /// <summary><c>unchecked</c></summary>
    public static ModelCheckStatus Unchecked { get; } = new("unchecked");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown =>
        Value is "accepted" or "refused" or "secret_missing" or "not_ready" or "unsupported" or "unchecked";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>accepted</c></summary>
        public const string Accepted = "accepted";

        /// <summary><c>refused</c></summary>
        public const string Refused = "refused";

        /// <summary><c>secret_missing</c></summary>
        public const string SecretMissing = "secret_missing";

        /// <summary><c>not_ready</c></summary>
        public const string NotReady = "not_ready";

        /// <summary><c>unsupported</c></summary>
        public const string Unsupported = "unsupported";

        /// <summary><c>unchecked</c></summary>
        public const string Unchecked = "unchecked";
    }

    static ModelCheckStatus IStringEnum<ModelCheckStatus>.FromValue(string value) => new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ModelCheckStatus(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
