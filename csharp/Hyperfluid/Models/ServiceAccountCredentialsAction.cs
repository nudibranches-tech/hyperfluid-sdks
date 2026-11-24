// this file is @generated
#pragma warning disable CA1707, CA1711, CA1716, CA1720 // identifiers follow the API's own names
using System.Text.Json.Serialization;

namespace Hyperfluid.Models;

/// <summary>
/// How a service account's credentials left the console.
/// </summary>
/// <param name="Value">The JSON value.</param>
[JsonConverter(typeof(StringEnumConverter<ServiceAccountCredentialsAction>))]
public readonly partial record struct ServiceAccountCredentialsAction(string Value)
    : IStringEnum<ServiceAccountCredentialsAction>
{
    /// <summary><c>download</c></summary>
    public static ServiceAccountCredentialsAction Download { get; } = new("download");

    /// <summary><c>rotate</c></summary>
    public static ServiceAccountCredentialsAction Rotate { get; } = new("rotate");

    /// <summary>Whether this SDK version knows the value.</summary>
    public bool IsKnown => Value is "download" or "rotate";

    /// <summary>The known values as constants, to <c>switch</c> on <see cref="Value"/>.</summary>
    public static class Values
    {
        /// <summary><c>download</c></summary>
        public const string Download = "download";

        /// <summary><c>rotate</c></summary>
        public const string Rotate = "rotate";
    }

    static ServiceAccountCredentialsAction IStringEnum<ServiceAccountCredentialsAction>.FromValue(string value) =>
        new(value);

    /// <summary>The value <paramref name="value"/>, known or not.</summary>
    /// <param name="value">The JSON value.</param>
    public static implicit operator ServiceAccountCredentialsAction(string value) => new(value);

    /// <inheritdoc/>
    public override string ToString() => Value ?? string.Empty;
}
