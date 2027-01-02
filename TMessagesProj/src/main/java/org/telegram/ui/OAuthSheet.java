package org.telegram.ui;

import static org.telegram.messenger.AndroidUtilities.dp;
import static org.telegram.messenger.AndroidUtilities.replaceSingleLink;
import static org.telegram.messenger.AndroidUtilities.replaceSingleLinkBold;
import static org.telegram.messenger.LocaleController.formatString;
import static org.telegram.messenger.LocaleController.getString;
import static org.telegram.ui.web.BotWebViewContainer.obj;

import android.app.Activity;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.PixelFormat;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import org.telegram.PhoneFormat.PhoneFormat;
import org.telegram.messenger.AndroidUtilities;
import org.telegram.messenger.ApplicationLoader;
import org.telegram.messenger.Emoji;
import org.telegram.messenger.FileLoader;
import org.telegram.messenger.ImageLocation;
import org.telegram.messenger.MediaDataController;
import org.telegram.messenger.NotificationCenter;
import org.telegram.messenger.R;
import org.telegram.messenger.UserConfig;
import org.telegram.messenger.UserObject;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.browser.Browser;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.TLEnumObject;
import org.telegram.tlgen.*;
import org.telegram.ui.ActionBar.AlertDialog;
import org.telegram.ui.ActionBar.BaseFragment;
import org.telegram.ui.ActionBar.BottomSheet;
import org.telegram.ui.ActionBar.Theme;
import org.telegram.ui.ActionBar.ThemeBind;
import org.telegram.ui.Cells.TextCheckCell;
import org.telegram.ui.Components.AlertsCreator;
import org.telegram.ui.Components.AvatarDrawable;
import org.telegram.ui.Components.BackupImageView;
import org.telegram.ui.Components.Bulletin;
import org.telegram.ui.Components.BulletinFactory;
import org.telegram.ui.Components.ItemOptions;
import org.telegram.ui.Components.LayoutHelper;
import org.telegram.ui.Components.ScaleStateListAnimator;
import org.telegram.ui.Components.TextHelper;
import org.telegram.ui.Components.Text;
import org.telegram.ui.Stories.recorder.ButtonWithCounterView;
import org.telegram.ui.Wallet.GramWalletTonConnect;
import org.telegram.ui.bots.BotWebViewSheet;
import org.telegram.ui.web.BotWebViewContainer;

import java.util.ArrayList;
import java.util.Collections;
import android.content.DialogInterface;
import org.telegram.ui.Opexgram.ar0;
import org.telegram.ui.Opexgram.d44;
import org.telegram.ui.Opexgram.f44;
import org.telegram.ui.Opexgram.fa;
import org.telegram.ui.Opexgram.fy2;
import org.telegram.ui.Opexgram.gb2;
import org.telegram.ui.Opexgram.jb2;
import org.telegram.ui.Opexgram.k72;
import org.telegram.ui.Opexgram.nv1;
import org.telegram.ui.Opexgram.of4;
import org.telegram.ui.Opexgram.ta2;
import org.telegram.ui.Opexgram.wq2;
import org.telegram.ui.Opexgram.xb0;
import org.telegram.ui.Opexgram.xt3;
import java.util.Arrays;
import java.util.Iterator;
import org.telegram.messenger.LocaleController;
import org.telegram.ui.OAuthSheet;
import org.telegram.ui.Opexgram.ij;
import org.telegram.ui.Opexgram.oc;
import org.telegram.ui.Opexgram.q92;
import org.telegram.messenger.R.drawable;
import org.telegram.messenger.R.raw;
import org.telegram.messenger.R.string;

public class OAuthSheet {

    public static void onMatchCodeSelected(String[] selectedMatchCode, Runnable accept, String code) {
        selectedMatchCode[0] = code;
        accept.run();
    }

    public static void onMatchCodeStickersLoaded(ArrayList<String> match_codes, BackupImageView[] buttons, TLRPC.TL_messages_stickerSet set) {
        if (set == null || set.set == null) return;
        for (int i = 0; i < match_codes.size(); ++i) {
            final String code = match_codes.get(i);

            TLRPC.Document document = null;
            for (int k = 0; k < set.packs.size(); ++k) {
                if (!set.packs.get(k).documents.isEmpty() && TextUtils.equals(set.packs.get(k).emoticon, code)) {
                    long documentId = set.packs.get(k).documents.get(0);
                    for (int j = 0; j < set.documents.size(); ++j) {
                        if (set.documents.get(j).id == documentId) {
                            document = set.documents.get(j);
                            break;
                        }
                    }
                    break;
                }
            }

            if (document != null) {
                final int size = 40;
                final Drawable thumb = Emoji.getEmojiBigDrawable(code);
                final TLRPC.PhotoSize photoSize = FileLoader.getClosestPhotoSizeWithSize(document.thumbs, size);
                buttons[i].setImage(
                    ImageLocation.getForDocument(document),
                    size + "_" + size,
                    ImageLocation.getForDocument(photoSize, document),
                    size + "_" + size,
                    thumb,
                    null
                );
            }
        }
    }


    private static BottomSheet showing;

    public static void handle(boolean external, int currentAccount, TLMethod_messages_requestUrlAuth request, TLGen_UrlAuthResult result) {
        handle(external, currentAccount, request, result, null, null, null, false, null);
    }

    public static int compareAccountLoginTime(Integer a, Integer b) {
        return Long.compare(UserConfig.getInstance(a).loginTime, UserConfig.getInstance(b).loginTime);
    }

    public static void handle(boolean external, int currentAccount, TLMethod_messages_requestUrlAuth request, TLGen_UrlAuthResult result, String originUrl, TLGen_UrlAuthResult prevResult, String matchCode, boolean sentPhoneNumber, BotWebViewContainer webView) {
        if (result instanceof TLGen_UrlAuthResult_urlAuthResultAccepted) {
            final TLGen_UrlAuthResult_urlAuthResultAccepted r = (TLGen_UrlAuthResult_urlAuthResultAccepted) result;
            if (webView != null) {
                if (TextUtils.isEmpty(request.in_app_origin)) return;
                if (!TextUtils.equals(webView.getOriginHost(), request.in_app_origin)) return;
            }
            if (TextUtils.isEmpty(r.url)) {
                String domain = null;
                if (prevResult instanceof TLGen_UrlAuthResult_urlAuthResultRequest) {
                    final TLGen_UrlAuthResult_urlAuthResultRequest req = (TLGen_UrlAuthResult_urlAuthResultRequest) prevResult;
                    if (req.is_app)
                        domain = !TextUtils.isEmpty(req.verified_app_name) ? req.verified_app_name : getString(R.string.UnverifiedApp);
                    else
                        domain = req.domain;
                }
                if (!TextUtils.isEmpty(domain)) {
                    final boolean withoutPhoneNumber = prevResult instanceof TLGen_UrlAuthResult_urlAuthResultRequest && ((TLGen_UrlAuthResult_urlAuthResultRequest) prevResult).request_phone_number && !sentPhoneNumber;
                    getBulletinFactory()
                        .createSimpleBulletin(R.raw.contact_check, getString(R.string.BotAuthLoggedInSuccessTitle), replaceSingleLinkBold(formatString(withoutPhoneNumber ? R.string.BotAuthLoggedInSuccessWithoutPhoneNumber : R.string.BotAuthLoggedInSuccess, domain), Theme.getColor(Theme.key_undo_cancelColor)))
                        .show();
                }
                if (webView != null) {
                    webView.notifyEvent("oauth_result_confirmed", obj("result_url", null));
                } else if (external) {
                    final BaseFragment fragment = LaunchActivity.getSafeLastFragment();
                    if (fragment == null) return;
                    final Context context = fragment.getContext();
                    if (context == null) return;
                    AndroidUtilities.runOnUIThread(() -> {
                        Activity activity = AndroidUtilities.findActivity(context);
                        if (activity == null) activity = LaunchActivity.instance;
                        if (activity != null && !activity.isFinishing()) {
                            activity.moveTaskToBack(true);
                        }
                    }, 800);
                }
            } else if (webView != null) {
                webView.notifyEvent("oauth_result_confirmed", obj("result_url", r.url));
            } else {
                final BaseFragment fragment = LaunchActivity.getSafeLastFragment();
                if (fragment == null) return;
                Browser.openUrlInSystemBrowser(fragment.getContext(), r.url, true);
            }
            return;
        } else if (result instanceof TLGen_UrlAuthResult_urlAuthResultDefault) {
            if (webView != null) return;
            if (!TextUtils.isEmpty(request.url)) {
                final BaseFragment fragment = LaunchActivity.getSafeLastFragment();
                if (fragment == null) return;
                AlertsCreator.showOpenUrlAlert(fragment, request.url, false, prevResult == null);
            } else if (!TextUtils.isEmpty(originUrl)) {
                final BaseFragment fragment = LaunchActivity.getSafeLastFragment();
                if (fragment == null) return;
                AlertsCreator.showOpenUrlAlert(fragment, originUrl, false, prevResult == null);
            }
            return;
        }

        if (!(result instanceof TLGen_UrlAuthResult_urlAuthResultRequest))
            return;
        final TLGen_UrlAuthResult_urlAuthResultRequest r = (TLGen_UrlAuthResult_urlAuthResultRequest) result;

        final BaseFragment fragment = LaunchActivity.getSafeLastFragment();
        if (fragment == null) return;
        final Context context = fragment.getContext();
        if (context == null) return;

        final Theme.ResourcesProvider resourcesProvider = fragment.getResourceProvider();
        BottomSheet.Builder b = new BottomSheet.Builder(context, false, fragment.getResourceProvider());

        FrameLayout container = new FrameLayout(context);
        b.setCustomView(container);

        final ArrayList<Integer> accountNumbers = new ArrayList<>();
        final boolean testBackend = ConnectionsManager.getInstance(currentAccount).isTestBackend();
        accountNumbers.clear();
        for (int a = 0; a < UserConfig.MAX_ACCOUNT_COUNT; a++) {
            if (UserConfig.getInstance(a).isClientActivated() && ConnectionsManager.getInstance(a).isTestBackend() == testBackend) {
                accountNumbers.add(a);
            }
        }
        Collections.sort(accountNumbers, OAuthSheet::compareAccountLoginTime);

        final boolean bot = request.peer != null;
        final boolean is_app = r.is_app;

        final FrameLayout accountSelectorLayout = new FrameLayout(context);
        final FrameLayout accountSelectorInnerLayout = new FrameLayout(context);
        ThemeBind.fillBackground(accountSelectorInnerLayout, Theme.createRoundRectDrawable(dp(14), fragment.getThemedColor(Theme.key_dialogBackgroundGray)), ThemeBind.of(Theme.key_dialogBackgroundGray), resourcesProvider);
        final BackupImageView accountImageView = new BackupImageView(context);
        accountImageView.setRoundRadius(dp(14));
        accountImageView.getImageReceiver().setCrossfadeWithOldImage(true);
        final AvatarDrawable accountAvatarDrawable = new AvatarDrawable();

        final int[] selectedAccount = new int[] { currentAccount };
        final TLGen_User self = UserConfig.getInstance(selectedAccount[0]).getCurrentUser();
        accountAvatarDrawable.setInfo(self);
        accountImageView.setForUserOrChat(self, accountAvatarDrawable);

        accountSelectorInnerLayout.addView(accountImageView, LayoutHelper.createFrame(28, 28, Gravity.LEFT | Gravity.FILL_VERTICAL));
        final ImageView accountSelectorIconView = new ImageView(context);
        accountSelectorIconView.setScaleType(ImageView.ScaleType.CENTER);
        ThemeBind.colorFilter(accountSelectorIconView, Theme.key_dialogTextGray3, resourcesProvider, PorterDuff.Mode.SRC_IN);
        accountSelectorIconView.setImageResource(R.drawable.arrows_select);
        accountSelectorInnerLayout.addView(accountSelectorIconView, LayoutHelper.createFrame(18, 18, Gravity.RIGHT | Gravity.CENTER_VERTICAL, 0, 0, 4, 0));
        accountSelectorLayout.addView(accountSelectorInnerLayout, LayoutHelper.createFrame(52, 28, Gravity.CENTER));
        accountSelectorLayout.setPadding(dp(8), dp(4), dp(8), 0);
        container.addView(accountSelectorLayout, LayoutHelper.createLinear(LayoutHelper.WRAP_CONTENT, LayoutHelper.WRAP_CONTENT, 0, Gravity.LEFT | Gravity.TOP, 6, 4, 6, 0));
        ScaleStateListAnimator.apply(accountSelectorLayout);
        if (accountNumbers.size() <= 1 || request.peer != null) {
            accountSelectorLayout.setVisibility(View.GONE);
        }

        final LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        container.addView(layout, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT, Gravity.FILL));

        final BackupImageView imageView = new BackupImageView(context);
        imageView.setRoundRadius(dp(40));
        AvatarDrawable avatarDrawable = new AvatarDrawable();
        avatarDrawable.setInfo(r.bot);
        imageView.setForUserOrChat(r.bot, avatarDrawable);
        layout.addView(imageView, LayoutHelper.createLinear(80, 80, Gravity.CENTER_HORIZONTAL | Gravity.TOP, 0, 21, 0, 16));

        final String domain;
        if (r.is_app)
            domain = !TextUtils.isEmpty(r.verified_app_name) ? r.verified_app_name : getString(R.string.UnverifiedApp);
        else
            domain = r.domain;

        final TextView titleView = TextHelper.makeTextView(context, 20, Theme.key_dialogTextBlack, true);
        titleView.setGravity(Gravity.CENTER);
        titleView.setText(AndroidUtilities.replaceSingleLinkKey(formatString(R.string.BotAuthTitle, domain), Theme.key_featuredStickers_addButton, fragment.getResourceProvider(), null));
        layout.addView(titleView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.CENTER_HORIZONTAL | Gravity.TOP, 32, 0, 32, 9.66f));

        final TextView subtitleView = TextHelper.makeTextView(context, 14, Theme.key_dialogTextBlack, false);
        subtitleView.setGravity(Gravity.CENTER);
        subtitleView.setText(AndroidUtilities.replaceTags(getString(is_app ? R.string.BotAuthAppSubtitle : bot ? R.string.BotAuthBotSubtitle : R.string.BotAuthSiteSubtitle)));
        layout.addView(subtitleView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.CENTER_HORIZONTAL | Gravity.TOP, 32, 0, 32, 24));

        if (!TextUtils.isEmpty(r.platform) || !TextUtils.isEmpty(r.browser) || !TextUtils.isEmpty(r.region) || !TextUtils.isEmpty(r.ip)) {

            LinearLayout layout2 = new LinearLayout(context);
            layout2.setClipToPadding(false);
            layout2.setClipChildren(false);
            layout2.setOrientation(LinearLayout.VERTICAL);
            ThemeBind.fillBackground(layout2, Theme.createRoundRectDrawableShadowed(dp(16), fragment.getThemedColor(Theme.key_windowBackgroundWhite)), ThemeBind.of(Theme.key_windowBackgroundWhite), resourcesProvider);
            layout.addView(layout2, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.TOP | Gravity.FILL_HORIZONTAL, 9, -3, 9, -3));

            if (!TextUtils.isEmpty(r.platform) || !TextUtils.isEmpty(r.browser)) {
                LinearLayout cell1 = new LinearLayout(context);
                cell1.setOrientation(LinearLayout.HORIZONTAL);

                ImageView imageView1 = new ImageView(context);
                imageView1.setImageResource(R.drawable.msg2_devices);
                ThemeBind.colorFilter(imageView1, Theme.key_dialogTextBlack, resourcesProvider, PorterDuff.Mode.SRC_IN);
                cell1.addView(imageView1, LayoutHelper.createLinear(24, 24, Gravity.CENTER_VERTICAL | Gravity.LEFT, 17, 0, 20, 0));

                LinearLayout textLayout = new LinearLayout(context);
                textLayout.setOrientation(LinearLayout.VERTICAL);
                cell1.addView(textLayout, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.TOP | Gravity.FILL_HORIZONTAL, 0, 10.66f, 20, 11));

                TextView text1 = TextHelper.makeTextView(context, 16, Theme.key_dialogTextBlack, false);
                text1.setText(TextUtils.isEmpty(r.platform) ? "—" : r.platform);
                textLayout.addView(text1, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.TOP | Gravity.FILL_HORIZONTAL, 0, 0, 0, 4.33f));

                TextView text2 = TextHelper.makeTextView(context, 13, Theme.key_windowBackgroundWhiteGrayText, false);
                text2.setText(TextUtils.isEmpty(r.browser) ? "—" : r.browser);
                textLayout.addView(text2, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.TOP | Gravity.FILL_HORIZONTAL));

                layout2.addView(cell1, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
            }
            if (!TextUtils.isEmpty(r.region) || !TextUtils.isEmpty(r.ip)) {
                LinearLayout cell1 = new LinearLayout(context);
                cell1.setOrientation(LinearLayout.HORIZONTAL);

                ImageView imageView1 = new ImageView(context);
                imageView1.setImageResource(R.drawable.msg2_language);
                ThemeBind.colorFilter(imageView1, Theme.key_dialogTextBlack, resourcesProvider, PorterDuff.Mode.SRC_IN);
                cell1.addView(imageView1, LayoutHelper.createLinear(24, 24, Gravity.CENTER_VERTICAL | Gravity.LEFT, 17, 0, 20, 0));

                LinearLayout textLayout = new LinearLayout(context);
                textLayout.setOrientation(LinearLayout.VERTICAL);
                cell1.addView(textLayout, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.TOP | Gravity.FILL_HORIZONTAL, 0, 10.66f, 20, 11));

                TextView text1 = TextHelper.makeTextView(context, 16, Theme.key_dialogTextBlack, false);
                text1.setText(TextUtils.isEmpty(r.region) ? "—" : r.region);
                textLayout.addView(text1, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.TOP | Gravity.FILL_HORIZONTAL, 0, 0, 0, 4.33f));

                TextView text2 = TextHelper.makeTextView(context, 13, Theme.key_windowBackgroundWhiteGrayText, false);
                text2.setText(TextUtils.isEmpty(r.ip) ? "—" : formatString(R.string.BotAuthBasedOnIP, r.ip));
                textLayout.addView(text2, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.TOP | Gravity.FILL_HORIZONTAL));

                layout2.addView(cell1, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT));
            }

            TextView underTextView = TextHelper.makeTextView(context, 14, Theme.key_windowBackgroundWhiteGrayText, false);
            underTextView.setText(getString(R.string.BotAuthInfo));
            layout.addView(underTextView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.TOP | Gravity.FILL_HORIZONTAL, 22, 5, 22, 20));
        }

        final TextCheckCell allowMessages;
        if (r.request_write_access) {
            FrameLayout frameLayout = new FrameLayout(context);
            ThemeBind.fillBackground(frameLayout, Theme.createRoundRectDrawableShadowed(dp(16), fragment.getThemedColor(Theme.key_windowBackgroundWhite)), ThemeBind.of(Theme.key_windowBackgroundWhite), resourcesProvider);
            allowMessages = new TextCheckCell(context, fragment.getResourceProvider());
            allowMessages.setTextAndCheck(getString(R.string.BotAuthAllowMessages), true, false);
            ThemeBind.selectorBackground(allowMessages, Theme.createRadSelectorDrawable(fragment.getThemedColor(Theme.key_windowBackgroundWhite), fragment.getThemedColor(Theme.key_listSelector), 16, 16), ThemeBind.of(Theme.key_windowBackgroundWhite), ThemeBind.of(Theme.key_listSelector), resourcesProvider);
            allowMessages.setOnClickListener(v -> {
                allowMessages.setChecked(!allowMessages.isChecked());
            });
            frameLayout.addView(allowMessages, LayoutHelper.createFrame(LayoutHelper.MATCH_PARENT, LayoutHelper.MATCH_PARENT, Gravity.FILL));
            layout.addView(frameLayout, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.FILL_HORIZONTAL, 9, -3, 9, -3));

            TextView underTextView = TextHelper.makeTextView(context, 14, Theme.key_windowBackgroundWhiteGrayText, false);
            underTextView.setText(formatString(R.string.BotAuthAllowMessagesInfo, UserObject.getUserName(r.bot)));
            layout.addView(underTextView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.TOP | Gravity.FILL_HORIZONTAL, 22, 6, 22, 20));
        } else {
            allowMessages = null;
        }

        final LinearLayout buttonsLayout = new LinearLayout(context);
        buttonsLayout.setOrientation(LinearLayout.HORIZONTAL);

        final ButtonWithCounterView cancel = new ButtonWithCounterView(context, fragment.getResourceProvider()).setRound();//.setNeutral();
        cancel.setColor(fragment.getThemedColor(Theme.key_text_RedRegular));
        if (cancel.getBackground() != null) {
            ThemeBind.fillBackground(cancel, cancel.getBackground(), ThemeBind.of(Theme.key_text_RedRegular), resourcesProvider);
        }
        cancel.setText(getString(R.string.Decline));
        buttonsLayout.addView(cancel, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 48, 1, Gravity.FILL, 0, 0, 5, 0));

        final ButtonWithCounterView login = new ButtonWithCounterView(context, fragment.getResourceProvider()).setRound();
        login.setText(getString(R.string.BotAuthLogin));
        buttonsLayout.addView(login, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 48, 1, Gravity.FILL, 5, 0, 0, 0));

        layout.addView(buttonsLayout, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.FILL_HORIZONTAL, 12, 12, 12, 8));

        final BottomSheet sheet = b.create();
        sheet.setDelegate(new BottomSheet.BottomSheetDelegate() {
            @Override public boolean canDismiss() {
                return !login.isLoading();
            }
        });
        final boolean[] dismissed = {false};
        final BottomSheet[] walletSheet = {null};
        final TLGen_InputTonConnectOauthSession[] walletGrant = {null};
        sheet.setBackgroundColorKey(Theme.key_windowBackgroundGray);

        final String[] selectedMatchCode = new String[] { matchCode };
        final Utilities.Callback<Integer> switchAccount = account -> {
            if (selectedAccount[0] == account || login.isLoading() || cancel.isLoading()) return;

            final AlertDialog progressDialog = new AlertDialog(ApplicationLoader.applicationContext, AlertDialog.ALERT_TYPE_SPINNER);
            progressDialog.showDelayed(200);

            ConnectionsManager.getInstance(account).sendRequestTyped(request, AndroidUtilities::runOnUIThread, (res, err) -> {
                progressDialog.dismiss();
                if (res != null) {
                    sheet.dismiss();
                    handle(external, account, request, res, originUrl, prevResult, selectedMatchCode[0], sentPhoneNumber, webView);
                } else if (err != null) {
                    if ("URL_EXPIRED".equalsIgnoreCase(err.text)) {
                        sheet.dismiss();
                        getBulletinFactory()
                            .createSimpleBulletin(R.raw.error, getString(R.string.BotAuthLoggedInFailTitle), TextUtils.isEmpty(domain) ? getString(R.string.BotAuthLoggedInFailNoDomain) : replaceSingleLinkBold(formatString(R.string.BotAuthLoggedInFail, domain), Theme.getColor(Theme.key_undo_cancelColor, resourcesProvider)))
                            .show();
                    } else {
                        BulletinFactory.of(sheet.topBulletinContainer, sheet.getResourcesProvider())
                            .showForError(err);
                    }
                }
            });
        };
        if (r.user_id_hint != 0 && UserConfig.getInstance(currentAccount).getClientUserId() != r.user_id_hint) {
            for (int account : accountNumbers) {
                if (UserConfig.getInstance(account).getClientUserId() == r.user_id_hint) {
                    switchAccount.run(account);
                    break;
                }
            }
        }
        accountSelectorLayout.setOnClickListener(v -> {
            ItemOptions i = ItemOptions.makeOptions(sheet.container, sheet.getResourcesProvider(), accountSelectorInnerLayout);
            for (int account : accountNumbers) {
                final TLGen_User user = UserConfig.getInstance(account).getCurrentUser();
                if (user == null) continue;
                i.addAccount(account, selectedAccount[0] == account, () -> switchAccount.run(account));
            }
            i
                .setDrawScrim(false)
                .setOnTopOfScrim()
                .setDimAlpha(0)
                .setGravity(Gravity.LEFT)
                .translate(-dp(8), -dp(8))
                .show();
        });
        final boolean[] processed = new boolean[1];
        cancel.setOnClickListener(v -> {
            if (login.isLoading()) return;
            if (request == null || TextUtils.isEmpty(request.url)) {
                processed[0] = true;
                sheet.dismiss();
                return;
            }

            if (cancel.isLoading()) return;
            cancel.setLoading(true);

            if (webView != null) {
                webView.notifyEvent("oauth_result_failed", obj());
            }

            final TLMethod_messages_declineUrlAuth req = new TLMethod_messages_declineUrlAuth();
            req.url = request.url;
            ConnectionsManager.getInstance(currentAccount).sendRequestTyped(req, AndroidUtilities::runOnUIThread, (res, err) -> {
                processed[0] = true;
                sheet.dismiss();
            });
        });
        final boolean[] allowPhoneNumber = new boolean[1];
        final BottomSheet[] showingMatchCodes = new BottomSheet[1];
        final Runnable accept = () -> {
            if (login.isLoading()) return;
            if (cancel.isLoading()) return;
            if (r.request_wallet && walletGrant[0] == null) return;

            login.setLoading(true);

            final TLMethod_messages_acceptUrlAuth req = new TLMethod_messages_acceptUrlAuth();
            if (TLObject.hasFlag(request.flags, TLObject.FLAG_1)) {
                req.flags |= TLObject.FLAG_1;
                req.peer = request.peer;
                req.msg_id = request.msg_id;
                req.button_id = request.button_id;
            }
            if (TLObject.hasFlag(request.flags, TLObject.FLAG_2)) {
                req.flags |= TLObject.FLAG_2;
                req.url = request.url;
            }
            if (selectedMatchCode[0] != null) {
                req.match_code = selectedMatchCode[0];
            }

            req.write_allowed = allowMessages != null && allowMessages.isChecked();
            req.share_phone_number = allowPhoneNumber[0];
            req.tonconnect_session = walletGrant[0];
            walletGrant[0] = null;

            final Runnable submit = () -> {
                if (dismissed[0]) {
                    if (req.tonconnect_session != null) {
                        java.util.Arrays.fill(req.tonconnect_session.challenge_answer, (byte) 0);
                    }
                    return;
                }
                ConnectionsManager.getInstance(selectedAccount[0]).sendRequestTyped(req, AndroidUtilities::runOnUIThread, (res, err) -> {
                    login.setLoading(false);
                    if (req.tonconnect_session != null) {
                        java.util.Arrays.fill(req.tonconnect_session.challenge_answer, (byte) 0);
                    }
                    processed[0] = true;
                    sheet.dismiss();
                    if (err != null) {
                        if ("URL_EXPIRED".equalsIgnoreCase(err.text)) {
                            getBulletinFactory()
                                .createSimpleBulletin(R.raw.error, getString(R.string.BotAuthLoggedInFailTitle), TextUtils.isEmpty(domain) ? getString(R.string.BotAuthLoggedInFailNoDomain) : replaceSingleLinkBold(formatString(R.string.BotAuthLoggedInFail, domain), Theme.getColor(Theme.key_undo_cancelColor, resourcesProvider)))
                                .show();
                        } else {
                            getBulletinFactory().showForError(err);
                        }
                    } else {
                        handle(external, selectedAccount[0], request, res, originUrl, r, null, req.share_phone_number, webView);
                    }
                });
            };
            submit.run();
        };
        final Runnable beforeAccept = () -> {
            if (!r.match_codes.isEmpty() && TextUtils.isEmpty(selectedMatchCode[0])) {
                showMatchCodeSheet(context, currentAccount, r.match_codes, r.domain, code -> onMatchCodeSelected(selectedMatchCode, accept, code), true, () -> {}, fragment.getResourceProvider());
            } else {
                accept.run();
            }
        };
        login.setOnClickListener(v -> {
            if (login.isLoading() || cancel.isLoading()) return;
            if (r.request_phone_number) {
                final TLGen_User selectedSelf = UserConfig.getInstance(selectedAccount[0]).getCurrentUser();
                new AlertDialog.Builder(context, fragment.getResourceProvider())
                    .setTitle(getString(R.string.BotAuthPhoneNumber))
                    .setMessage(AndroidUtilities.replaceTags(formatString(R.string.BotAuthPhoneNumberText, bot && !is_app ? UserObject.getUserName(r.bot) : domain, PhoneFormat.getInstance().format("+" + selectedSelf.phone).replaceAll(" ", " "))))
                    .setNegativeButton(getString(R.string.BotAuthPhoneNumberDeny), (di, w) -> {
                        allowPhoneNumber[0] = false;
                        beforeAccept.run();
                    })
                    .setPositiveButton(getString(R.string.BotAuthPhoneNumberAccept), (di, w) -> {
                        allowPhoneNumber[0] = true;
                        beforeAccept.run();
                    })
                    .makeRed(AlertDialog.BUTTON_NEGATIVE)
                    .show();
            } else {
                beforeAccept.run();
            }
        });
        sheet.setOnDismissListener(d -> {
            dismissed[0] = true;
            if (walletGrant[0] != null) {
                java.util.Arrays.fill(walletGrant[0].challenge_answer, (byte) 0);
                walletGrant[0] = null;
            }
            if (walletSheet[0] != null) {
                walletSheet[0].dismiss();
                walletSheet[0] = null;
            }
            showing = null;
            if (showingMatchCodes[0] != null) {
                showingMatchCodes[0].dismiss();
                showingMatchCodes[0] = null;
            }
        });

        if (showing != null) {
            showing.dismiss();
            showing = null;
        }

        final Runnable showConfirmation = () -> {
            if (!r.request_wallet) {
                showing = sheet;
                sheet.show();
                return;
            }
            walletSheet[0] = GramWalletTonConnect.showOauthConnectSheet(context, selectedAccount[0], r, resourcesProvider,
                    session -> {
                        walletSheet[0] = null;
                        showing = null;
                        if (dismissed[0]) {
                            java.util.Arrays.fill(session.challenge_answer, (byte) 0);
                            return;
                        }
                        walletGrant[0] = session;
                        if (r.request_write_access || r.request_phone_number) {
                            // Keep explicit consent for any additional OAuth permissions.
                            showing = sheet;
                            sheet.show();
                        } else {
                            beforeAccept.run();
                        }
                    }, () -> {
                        walletSheet[0] = null;
                        showing = null;
                        dismissed[0] = true;
                    });
            showing = walletSheet[0];
        };

        if (!r.match_codes_first || r.match_codes.isEmpty() || !TextUtils.isEmpty(selectedMatchCode[0])) {
            showConfirmation.run();
        } else {
            showing = showMatchCodeSheet(context, currentAccount, r.match_codes, domain, code -> {
                final AlertDialog progressDialog = new AlertDialog(context, AlertDialog.ALERT_TYPE_SPINNER);
                progressDialog.showDelayed(200);

                final TLMethod_messages_checkUrlAuthMatchCode req = new TLMethod_messages_checkUrlAuthMatchCode();
                req.match_code = selectedMatchCode[0] = code;
                req.url = request.url;
                ConnectionsManager.getInstance(currentAccount).sendRequestTyped(req, AndroidUtilities::runOnUIThread, (res, err) -> {
                    progressDialog.dismiss();
                    if (TLGen_Bool.boolTrue.is(res)) {
                        showConfirmation.run();
                    } else {
                        if (showing != null) {
                            showing.dismiss();
                            showing = null;
                        }
                        getBulletinFactory()
                            .createSimpleBulletin(R.raw.error, getString(R.string.BotAuthLoggedInFailTitle), TextUtils.isEmpty(domain) ? getString(R.string.BotAuthLoggedInFailNoDomain) : replaceSingleLinkBold(formatString(R.string.BotAuthLoggedInFail, domain), Theme.getColor(Theme.key_undo_cancelColor, resourcesProvider)))
                            .show();
                    }
                });
            }, false, () -> {
                showing = null;
                if (!processed[0]) {
                    processed[0] = true;

                    if (webView != null) {
                        webView.notifyEvent("oauth_result_failed", obj());
                    }

                    if (request != null && !TextUtils.isEmpty(request.url)) {
                        final TLMethod_messages_declineUrlAuth req = new TLMethod_messages_declineUrlAuth();
                        req.url = request.url;
                        ConnectionsManager.getInstance(currentAccount).sendRequest(req, null);
                    }
                }
            }, fragment.getResourceProvider());
        }
    }

    public static BottomSheet showMatchCodeSheet(
        Context context,
        int currentAccount,
        ArrayList<String> match_codes,
        String domain,
        Utilities.Callback<String> onSelected,
        boolean cancel,
        Runnable onCancel,
        Theme.ResourcesProvider resourcesProvider
    ) {
        final BottomSheet[] sheet = new BottomSheet[1];
        final BottomSheet.Builder b = new BottomSheet.Builder(context);

        final LinearLayout layout = new LinearLayout(context);
        layout.setOrientation(LinearLayout.VERTICAL);
        b.setCustomView(layout);

        final TextView titleView = new TextView(context);
        titleView.setTypeface(AndroidUtilities.bold());
        titleView.setGravity(Gravity.CENTER);
        titleView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 18);
        ThemeBind.textColor(titleView, Theme.key_windowBackgroundWhiteBlackText, resourcesProvider);
        layout.addView(titleView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.CENTER_HORIZONTAL, 0, 25, 0, 19));

        final LinearLayout buttonsLayout = new LinearLayout(context);
        buttonsLayout.setOrientation(LinearLayout.HORIZONTAL);
        buttonsLayout.setGravity(Gravity.CENTER);
        buttonsLayout.setPadding(0, dp(19), 0, dp(19));
        layout.addView(buttonsLayout, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.CENTER_HORIZONTAL, 0, 0, 0, 0));

        int accountForEmoji = currentAccount;
        if (ConnectionsManager.getInstance(accountForEmoji).isTestBackend()) {
            for (int i = 0; i < UserConfig.MAX_ACCOUNT_COUNT; ++i) {
                if (UserConfig.getInstance(i).isClientActivated() && !ConnectionsManager.getInstance(i).isTestBackend()) {
                    accountForEmoji = i;
                    break;
                }
            }
        }
        boolean emojis = true;
        final BackupImageView[] buttons = new BackupImageView[match_codes.size()];
        for (int i = 0; i < match_codes.size(); ++i) {
            final String code = match_codes.get(i);
            final FrameLayout buttonLayout = new FrameLayout(context);
            ThemeBind.fillBackground(buttonLayout, Theme.createCircleDrawable(dp(70), Theme.multAlpha(Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider), 0.05f)), ThemeBind.multAlpha(Theme.key_windowBackgroundWhiteBlackText, 0.05f), resourcesProvider);

            Drawable thumb = Emoji.getEmojiBigDrawable(code);
            if (thumb == null) {
                final Text text = new Text(code, 30, AndroidUtilities.bold());
                thumb = new Drawable() {
                    @Override
                    public void draw(@NonNull Canvas canvas) {
                        text.draw(canvas, getBounds().centerX() - text.getCurrentWidth() / 2f, getBounds().centerY(), Theme.getColor(Theme.key_windowBackgroundWhiteBlackText, resourcesProvider), 1.0f);
                    }
                    @Override
                    public int getOpacity() {
                        return PixelFormat.TRANSPARENT;
                    }
                    @Override
                    public void setAlpha(int alpha) {}
                    @Override
                    public void setColorFilter(@Nullable ColorFilter colorFilter) {}
                };
                emojis = false;
            }
            final BackupImageView buttonImage = buttons[i] = new BackupImageView(context);
            buttonImage.getImageReceiver().setCurrentAccount(accountForEmoji);
            buttonImage.setImage(null, null, null, null, thumb, null);
            NotificationCenter.listenEmojiLoading(buttonImage);
            buttonLayout.addView(buttonImage, LayoutHelper.createFrame(40, 40, Gravity.CENTER));

            buttonsLayout.addView(buttonLayout, LayoutHelper.createLinear(70, 70, Gravity.CENTER_VERTICAL, i == 0 ? 0 : 24, 0, 0, 0));
            ScaleStateListAnimator.apply(buttonLayout);
            buttonLayout.setOnClickListener(v -> {
                if (sheet[0] != null) {
                    sheet[0].dismiss();
                    sheet[0] = null;
                    onSelected.run(code);
                }
            });
        }
        final TLGen_InputStickerSet_inputStickerSetShortName inputStickerSetShortName = new TLGen_InputStickerSet_inputStickerSetShortName();
        inputStickerSetShortName.short_name = "RestrictedEmoji";
        MediaDataController.getInstance(accountForEmoji).getStickerSet(inputStickerSetShortName, null, false, set -> onMatchCodeStickersLoaded(match_codes, buttons, set));

        titleView.setText(getString(emojis ? R.string.BotAuthSelectEmoji : R.string.BotAuthSelectCode));

        final TextView footerView = new TextView(context);
        footerView.setGravity(Gravity.CENTER);
        footerView.setTextSize(TypedValue.COMPLEX_UNIT_DIP, 12);
        ThemeBind.textColor(footerView, Theme.key_windowBackgroundWhiteGrayText, resourcesProvider);
        footerView.setText(AndroidUtilities.replaceSingleLinkKey(formatString(R.string.BotAuthLoginRequestFrom, domain), Theme.key_featuredStickers_addButton, null, null));
        layout.addView(footerView, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, LayoutHelper.WRAP_CONTENT, Gravity.CENTER_HORIZONTAL, 0, 23, 0, 11));

        final ButtonWithCounterView button = new ButtonWithCounterView(context, resourcesProvider).setRound();
        if (cancel) {
            button.setNeutral();
            button.setText(getString(R.string.Cancel));
        } else {
            button.setColor(Theme.getColor(Theme.key_text_RedRegular, resourcesProvider));
            if (button.getBackground() != null) {
                ThemeBind.fillBackground(button, button.getBackground(), ThemeBind.of(Theme.key_text_RedRegular), resourcesProvider);
            }
            button.setText(getString(R.string.Decline));
        }
        layout.addView(button, LayoutHelper.createLinear(LayoutHelper.MATCH_PARENT, 48, Gravity.FILL_HORIZONTAL, 12, 12, 12, 12));
        button.setOnClickListener(v -> {
            if (button.isLoading()) return;
            if (sheet[0] != null) {
                sheet[0].dismiss();
                sheet[0] = null;
                onCancel.run();
            }
        });

        return sheet[0] = b.show();
    }

    public static BulletinFactory getBulletinFactory() {
        final BaseFragment fragment = LaunchActivity.getSafeLastFragment();
        if (!BotWebViewSheet.activeSheets.isEmpty()) {
            BotWebViewSheet sheet = null;
            for (BotWebViewSheet s : BotWebViewSheet.activeSheets) {
                if (s.attached) {
                    sheet = s;
                }
            }
            if (sheet != null) {
                final Context context = fragment != null && fragment.getParentActivity() != null ? fragment.getParentActivity() : LaunchActivity.instance != null ? LaunchActivity.instance : ApplicationLoader.applicationContext;
                return BulletinFactory.of(Bulletin.BulletinWindow.make(context), null);
//                return sheet.getBulletinFactory();
            }
        }
        if (!ArticleViewer.activeSheets.isEmpty()) {
            ArticleViewer sheet = null;
            for (ArticleViewer s : ArticleViewer.activeSheets) {
                if (s.isVisible()) {
                    sheet = s;
                }
            }
//            if (sheet != null && sheet.sheet != null && sheet.sheet.getBulletinFactory() != null) {
//                return sheet.sheet.getBulletinFactory();
//            }
            if (sheet != null) {
                final Context context = fragment != null && fragment.getParentActivity() != null ? fragment.getParentActivity() : LaunchActivity.instance != null ? LaunchActivity.instance : ApplicationLoader.applicationContext;
                return BulletinFactory.of(Bulletin.BulletinWindow.make(context), null);
            }
        }
        if (fragment != null && fragment.getLastSheet() != null && fragment.getLastSheet().getBulletinFactory() != null)
            return fragment.getLastSheet().getBulletinFactory();
        return BulletinFactory.of(fragment);
    }



public static void s() {
        org.telegram.ui.OAuthSheet.opex_lambda$handle$13();
    }


    public static /* synthetic */ void opex_lambda$handle$13() {
    }


        public static /* synthetic */ void opex_lambda$handle$5(Utilities.Callback callback, int i) {
        callback.run(Integer.valueOf(i));
    }


        public static /* synthetic */ void opex_lambda$handle$21(TLGen_UrlAuthResult_urlAuthResultRequest tL_urlAuthResultRequest, BottomSheet bottomSheet, BottomSheet[] bottomSheetArr, Context context, int[] iArr, Theme.ResourcesProvider resourcesProvider, boolean[] zArr, TLGen_InputTonConnectOauthSession[] inputtonconnectoauthsessionArr, Runnable runnable) {
        if (!tL_urlAuthResultRequest.request_wallet) {
            showing = bottomSheet;
            bottomSheet.show();
        } else {
            BottomSheet showOauthConnectSheet = GramWalletTonConnect.showOauthConnectSheet(context, iArr[0], tL_urlAuthResultRequest, resourcesProvider, new jb2(bottomSheetArr, zArr, inputtonconnectoauthsessionArr, tL_urlAuthResultRequest, bottomSheet, runnable, (byte) 5), new xt3(bottomSheetArr, zArr, (byte) 25));
            bottomSheetArr[0] = showOauthConnectSheet;
            showing = showOauthConnectSheet;
        }
    }


        public static /* synthetic */ void opex_lambda$showMatchCodeSheet$27(ButtonWithCounterView buttonWithCounterView, BottomSheet[] bottomSheetArr, Runnable runnable, View view) {
        BottomSheet bottomSheet;
        if (buttonWithCounterView.isLoading() || (bottomSheet = bottomSheetArr[0]) == null) {
            return;
        }
        bottomSheet.opex_lambda$new$0();
        bottomSheetArr[0] = null;
        runnable.run();
    }


        public static /* synthetic */ void opex_lambda$handle$19(BottomSheet[] bottomSheetArr, boolean[] zArr, TLGen_InputTonConnectOauthSession[] inputtonconnectoauthsessionArr, TLGen_UrlAuthResult_urlAuthResultRequest tL_urlAuthResultRequest, BottomSheet bottomSheet, Runnable runnable, TLGen_InputTonConnectOauthSession inputtonconnectoauthsession) {
        bottomSheetArr[0] = null;
        showing = null;
        if (zArr[0]) {
            Arrays.fill(inputtonconnectoauthsession.challenge_answer, (byte) 0);
            return;
        }
        inputtonconnectoauthsessionArr[0] = inputtonconnectoauthsession;
        if (!tL_urlAuthResultRequest.request_write_access && !tL_urlAuthResultRequest.request_phone_number) {
            runnable.run();
        } else {
            showing = bottomSheet;
            bottomSheet.show();
        }
    }


        public static /* synthetic */ void opex_lambda$handle$2(TextCheckCell textCheckCell, View view) {
        textCheckCell.setChecked(!textCheckCell.isChecked());
    }


        public static /* synthetic */ void opex_lambda$showMatchCodeSheet$25(BottomSheet[] bottomSheetArr, Utilities.Callback callback, String str, View view) {
        BottomSheet bottomSheet = bottomSheetArr[0];
        if (bottomSheet != null) {
            bottomSheet.opex_lambda$new$0();
            bottomSheetArr[0] = null;
            callback.run(str);
        }
    }


        public static /* synthetic */ void opex_lambda$handle$7(boolean[] zArr, BottomSheet bottomSheet, TLEnumObject<TLGen_Bool> bool, TLRPC.TL_error tL_error) {
        zArr[0] = true;
        bottomSheet.opex_lambda$new$0();
    }


public static void x(boolean[] p0, org.telegram.ui.web.BotWebViewContainer p1, TLMethod_messages_requestUrlAuth p2, int p3) {
        org.telegram.ui.OAuthSheet.opex_lambda$handle$24(p0, p1, p2, p3);
    }


    public static /* synthetic */ void opex_lambda$handle$24(boolean[] zArr, BotWebViewContainer botWebViewContainer, TLMethod_messages_requestUrlAuth tL_messages_requestUrlAuth, int i) {
        showing = null;
        if (zArr[0]) {
            return;
        }
        zArr[0] = true;
        if (botWebViewContainer != null) {
            botWebViewContainer.notifyEvent("oauth_result_failed", BotWebViewContainer.obj());
        }
        if (tL_messages_requestUrlAuth == null || TextUtils.isEmpty(tL_messages_requestUrlAuth.url)) {
            return;
        }
        TLMethod_messages_declineUrlAuth tL_messages_declineUrlAuth = new TLMethod_messages_declineUrlAuth();
        tL_messages_declineUrlAuth.url = tL_messages_requestUrlAuth.url;
        ConnectionsManager.getInstance(i).sendRequest(tL_messages_declineUrlAuth, null);
    }


public static void r(TLGen_UrlAuthResult_urlAuthResultRequest p0, java.lang.String[] p1, android.content.Context p2, int p3, org.telegram.ui.Opexgram.f44 p4, org.telegram.ui.ActionBar.BaseFragment p5) {
        org.telegram.ui.OAuthSheet.opex_lambda$handle$14(p0, p1, p2, p3, p4, p5);
    }


public static void z(org.telegram.ui.Stories.recorder.ButtonWithCounterView p0, org.telegram.ui.Stories.recorder.ButtonWithCounterView p1, TLGen_UrlAuthResult_urlAuthResultRequest p2, TLGen_InputTonConnectOauthSession[] p3, TLMethod_messages_requestUrlAuth p4, java.lang.String[] p5, org.telegram.ui.Cells.TextCheckCell p6, boolean[] p7, boolean[] p8, int[] p9, boolean[] p10, org.telegram.ui.ActionBar.BottomSheet p11, java.lang.String p12, org.telegram.ui.ActionBar.Theme.ResourcesProvider p13, boolean p14, java.lang.String p15, org.telegram.ui.web.BotWebViewContainer p16) {
        org.telegram.ui.OAuthSheet.opex_lambda$handle$11(p0, p1, p2, p3, p4, p5, p6, p7, p8, p9, p10, p11, p12, p13, p14, p15, p16);
    }


    public static /* synthetic */ void opex_lambda$handle$14(TLGen_UrlAuthResult_urlAuthResultRequest tL_urlAuthResultRequest, String[] strArr, Context context, int i, Runnable runnable, BaseFragment baseFragment) {
        if (tL_urlAuthResultRequest.match_codes.isEmpty() || !TextUtils.isEmpty(strArr[0])) {
            runnable.run();
        } else {
            showMatchCodeSheet(context, i, tL_urlAuthResultRequest.match_codes, tL_urlAuthResultRequest.domain, new k72(strArr, runnable, (byte) 12), true, new wq2((byte) 17), baseFragment.getResourceProvider());
        }
    }


public static void c(android.content.Context p0) {
        org.telegram.ui.OAuthSheet.opex_lambda$handle$0(p0);
    }


    public static /* synthetic */ void opex_lambda$handle$0(Context context) {
        Activity findActivity = AndroidUtilities.findActivity(context);
        if (findActivity == null) {
            findActivity = LaunchActivity.instance;
        }
        if (findActivity == null || findActivity.isFinishing()) {
            return;
        }
        findActivity.moveTaskToBack(true);
    }




    public static void q(AlertDialog dialog, Runnable onSuccess, String domain, Theme.ResourcesProvider resourcesProvider, TLEnumObject<TLGen_Bool> result, TLRPC.TL_error error) {
        opex_lambda$handle$22(dialog, onSuccess, domain, resourcesProvider, result, error);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void opex_lambda$handle$22(AlertDialog alertDialog, Runnable runnable, String str, Theme.ResourcesProvider resourcesProvider, TLEnumObject<TLGen_Bool> bool, TLRPC.TL_error tL_error) {
        alertDialog.dismiss();
        if (TLGen_Bool.boolTrue.is(bool)) {
            runnable.run();
            return;
        }
        BottomSheet bottomSheet = showing;
        if (bottomSheet != null) {
            bottomSheet.opex_lambda$new$0();
            showing = null;
        }
        getBulletinFactory().createSimpleBulletin(R.raw.error, LocaleController.getString(R.string.BotAuthLoggedInFailTitle), TextUtils.isEmpty(str) ? LocaleController.getString(R.string.BotAuthLoggedInFailNoDomain) : AndroidUtilities.replaceSingleLinkBold(LocaleController.formatString(R.string.BotAuthLoggedInFail, str), Theme.getColor(Theme.key_undo_cancelColor, resourcesProvider))).show();
    }


    private static void opex_lambda$handle$9(ButtonWithCounterView login, TLMethod_messages_acceptUrlAuth request, boolean[] processed, BottomSheet sheet, String domain, Theme.ResourcesProvider resourcesProvider, boolean external, int[] selectedAccount, TLMethod_messages_requestUrlAuth originalRequest, String originUrl, TLGen_UrlAuthResult_urlAuthResultRequest previousResult, BotWebViewContainer webView, TLGen_UrlAuthResult result, TLRPC.TL_error error) {
        login.setLoading(false);
        if (request.tonconnect_session != null) {
            Arrays.fill(request.tonconnect_session.challenge_answer, (byte) 0);
        }
        processed[0] = true;
        sheet.dismiss();
        if (error != null) {
            if ("URL_EXPIRED".equalsIgnoreCase(error.text)) {
                getBulletinFactory()
                    .createSimpleBulletin(R.raw.error, getString(R.string.BotAuthLoggedInFailTitle), TextUtils.isEmpty(domain) ? getString(R.string.BotAuthLoggedInFailNoDomain) : replaceSingleLinkBold(formatString(R.string.BotAuthLoggedInFail, domain), Theme.getColor(Theme.key_undo_cancelColor, resourcesProvider)))
                    .show();
            } else {
                getBulletinFactory().showForError(error);
            }
        } else {
            handle(external, selectedAccount[0], originalRequest, result, originUrl, previousResult, null, request.share_phone_number, webView);
        }
    }

    private static void opex_lambda$handle$10(boolean[] dismissed, TLMethod_messages_acceptUrlAuth request, int[] selectedAccount, ButtonWithCounterView login, boolean[] processed, BottomSheet sheet, String domain, Theme.ResourcesProvider resourcesProvider, boolean external, TLMethod_messages_requestUrlAuth originalRequest, String originUrl, TLGen_UrlAuthResult_urlAuthResultRequest previousResult, BotWebViewContainer webView) {
        if (dismissed[0]) {
            if (request.tonconnect_session != null) {
                Arrays.fill(request.tonconnect_session.challenge_answer, (byte) 0);
            }
            return;
        }
        ConnectionsManager.getInstance(selectedAccount[0]).sendRequestTyped(request, AndroidUtilities::runOnUIThread, (result, error) ->
            opex_lambda$handle$9(login, request, processed, sheet, domain, resourcesProvider, external, selectedAccount, originalRequest, originUrl, previousResult, webView, result, error)
        );
    }

    private static void opex_lambda$handle$11(ButtonWithCounterView login, ButtonWithCounterView cancel, TLGen_UrlAuthResult_urlAuthResultRequest result, TLGen_InputTonConnectOauthSession[] walletGrant, TLMethod_messages_requestUrlAuth request, String[] selectedMatchCode, TextCheckCell allowMessages, boolean[] allowPhoneNumber, boolean[] dismissed, int[] selectedAccount, boolean[] processed, BottomSheet sheet, String domain, Theme.ResourcesProvider resourcesProvider, boolean external, String originUrl, BotWebViewContainer webView) {
        if (login.isLoading() || cancel.isLoading() || (result.request_wallet && walletGrant[0] == null)) {
            return;
        }
        login.setLoading(true);
        final TLMethod_messages_acceptUrlAuth acceptRequest = new TLMethod_messages_acceptUrlAuth();
        if (TLObject.hasFlag(request.flags, 2)) {
            acceptRequest.flags |= 2;
            acceptRequest.peer = request.peer;
            acceptRequest.msg_id = request.msg_id;
            acceptRequest.button_id = request.button_id;
        }
        if (TLObject.hasFlag(request.flags, 4)) {
            acceptRequest.flags |= 4;
            acceptRequest.url = request.url;
        }
        if (selectedMatchCode[0] != null) {
            acceptRequest.match_code = selectedMatchCode[0];
        }
        acceptRequest.write_allowed = allowMessages != null && allowMessages.isChecked();
        acceptRequest.share_phone_number = allowPhoneNumber[0];
        acceptRequest.tonconnect_session = walletGrant[0];
        walletGrant[0] = null;
        opex_lambda$handle$10(dismissed, acceptRequest, selectedAccount, login, processed, sheet, domain, resourcesProvider, external, request, originUrl, result, webView);
    }

    public static void opex_lambda$handle$20(BottomSheet[] bottomSheetArr, boolean[] zArr) {
        bottomSheetArr[0] = null;
        showing = null;
        zArr[0] = true;
    }

    public static void a(org.telegram.ui.ActionBar.BottomSheet[] p0, boolean[] p1) {
        org.telegram.ui.OAuthSheet.opex_lambda$handle$20(p0, p1);
    }
}
